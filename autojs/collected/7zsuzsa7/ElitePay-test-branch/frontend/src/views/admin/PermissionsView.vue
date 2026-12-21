<template>
  <div class="perm-page">
    <!-- Left panel: User authorization list (swapped from right side) -->
    <!-- 整站权限闸门审计:近 N 天按规则会被拒的调用(observe 放行只记录 / strict 真拦),按人 × 权限项汇总,方便补勾 -->
    <section class="panel audit-panel">
      <div class="section-head">
        <h2>{{ $t('permissions.auditTitle') }} <span :class="['pill', audit.mode === 'strict' ? 'err' : 'ok']" style="font-size:11px;margin-left:6px">{{ audit.mode === 'strict' ? $t('permissions.modeStrict') : $t('permissions.modeObserve') }}</span></h2>
        <span style="display:flex;gap:8px;align-items:center">
          <select v-model.number="auditDays" @change="loadAudit"><option :value="1">24h</option><option :value="7">7d</option><option :value="30">30d</option></select>
          <button @click="loadAudit" :disabled="auditLoading">{{ $t('common.refresh') }}</button>
        </span>
      </div>
      <p class="muted" style="font-size:12px;margin:0 0 8px">{{ $t('permissions.auditHint') }}</p>
      <div v-if="!audit.rows.length" class="muted" style="font-size:13px;padding:8px 0">{{ auditLoading ? $t('common.loading') : $t('permissions.auditEmpty') }}</div>
      <table v-else class="data-table">
        <thead><tr><th>{{ $t('permissions.user') }}</th><th>{{ $t('permissions.auditCode') }}</th><th>{{ $t('permissions.auditKind') }}</th><th>{{ $t('permissions.auditHits') }}</th><th>{{ $t('permissions.auditLast') }}</th><th>{{ $t('permissions.auditPaths') }}</th></tr></thead>
        <tbody>
          <tr v-for="r in audit.rows" :key="r.username + '|' + r.code + '|' + r.kind">
            <td><b>{{ r.username || ('#' + r.admin_user_id) }}</b></td>
            <td><span v-if="r.code">{{ permName(r.code) }} <code style="font-size:11px;color:#94a3b8">{{ r.code }}</code></span><span v-else class="pill err">{{ $t('permissions.auditUnmapped') }}</span></td>
            <td><span :class="['pill', r.kind.includes('write') ? 'err' : 'ok']" style="font-size:11px">{{ r.kind.includes('write') ? $t('permissions.auditWrite') : $t('permissions.auditRead') }}</span></td>
            <td>{{ r.hits }}<span v-if="Number(r.denied)" style="color:#dc2626"> ({{ r.denied }} {{ $t('permissions.auditDenied') }})</span></td>
            <td style="font-size:12px;white-space:nowrap">{{ fmtTime(r.last_at) }}</td>
            <td style="font-size:11px;color:#64748b;word-break:break-all">{{ String(r.sample_paths || '').split('|').join(' · ') }}</td>
          </tr>
        </tbody>
      </table>
    </section>

    <section class="panel user-panel">
      <div class="section-head">
        <h2>{{ $t('permissions.adminAuth') }}</h2>
        <button @click="loadAll">{{ $t('common.refresh') }}</button>
      </div>
      <div v-if="superHolders.length > 1" class="super-warn">
        ⚠️ {{ $t('permissions.superAdminMany', { n: superHolders.length, names: superHolders.map(u => u.username).join(', ') }) }}
      </div>
      <div v-else-if="superHolders.length === 1" class="super-note">
        👑 {{ $t('permissions.superAdminOne', { name: superHolders[0].username }) }}
      </div>
      <table class="data-table">
        <thead>
          <tr>
            <th>{{ $t('permissions.user') }}</th>
            <th>{{ $t('permissions.source') }}</th>
            <th>{{ $t('permissions.role') }}</th>
            <th>{{ $t('common.status') }}</th>
            <th>{{ $t('common.actions') }}</th>
          </tr>
        </thead>
        <tbody>
          <tr v-if="!users.length">
            <td colspan="5" class="empty">{{ $t('permissions.noAdmins') }}</td>
          </tr>
          <tr v-for="u in users" :key="u.id">
            <td>
              <strong>{{ u.display_name || u.username }}</strong>
              <div class="muted">{{ u.username }}</div>
            </td>
            <td>{{ u.gpo_user_id ? 'SSO' : $t('permissions.local') }}</td>
            <td>
              <span v-for="r in u.roles" :key="r.id" class="role-chip">{{ r.name }}</span>
              <span v-if="!u.roles?.length" class="muted">{{ $t('permissions.unauthorized') }}</span>
            </td>
            <td>{{ u.status }}</td>
            <td><button @click="openUserRoles(u)">{{ $t('permissions.assignRole') }}</button></td>
          </tr>
        </tbody>
      </table>
    </section>

    <!-- Right panel: Role list & permissions config (swapped from left side) -->
    <section class="panel role-panel">
      <div class="section-head">
        <h2>{{ $t('permissions.rolePermissions') }}</h2>
        <button class="primary" @click="openCreateRole">{{ $t('permissions.addRole') }}</button>
      </div>
      <div class="role-list">
        <button
          v-for="role in roles"
          :key="role.id"
          class="role-item"
          :class="{ active: selectedRole?.id === role.id }"
          @click="selectRole(role)"
        >
          <span>
            <strong>{{ role.name }}</strong>
            <small>{{ role.code }}</small>
          </span>
          <em>{{ role.status === 'active' ? $t('permissions.statusActive') : $t('permissions.statusDisabled') }}</em>
        </button>
      </div>

      <div v-if="selectedRole" class="edit-box">
        <div class="form-grid">
          <label>{{ $t('permissions.roleName') }}
            <input v-model.trim="roleForm.name" />
          </label>
          <label>{{ $t('common.status') }}
            <select v-model="roleForm.status" :disabled="selectedRole.is_system && selectedRole.code === 'super_admin'">
              <option value="active">{{ $t('permissions.statusActive') }}</option>
              <option value="disabled">{{ $t('permissions.statusDisabled') }}</option>
            </select>
          </label>
          <label class="wide">{{ $t('permissions.description') }}
            <input v-model.trim="roleForm.description" />
          </label>
        </div>

        <div class="tier-legend">
          <span><b>{{ $t('permissions.tierView') }}</b> {{ $t('permissions.tierViewHint') }}</span>
          <span><b>{{ $t('permissions.tierEdit') }}</b> {{ $t('permissions.tierEditHint') }}</span>
          <span class="money"><b>{{ $t('permissions.tierMoney') }}</b> {{ $t('permissions.tierMoneyHint') }}</span>
        </div>
        <div class="perm-toolbar">
          <strong>{{ $t('permissions.permSettings') }}</strong>
          <div style="display:flex;gap:6px">
            <button type="button" @click="selectAllVisible">{{ $t('permissions.selectAll') }}</button>
            <button type="button" @click="clearSelected">{{ $t('permissions.clear') }}</button>
            <button type="button" @click="expandAll">{{ $t('permissions.expand') }}</button>
            <button type="button" @click="collapseAll">{{ $t('permissions.collapse') }}</button>
          </div>
        </div>
        <div class="perm-tree">
          <div v-for="menu1 in treeData" :key="menu1.code" class="tree-node-l1">
            <!-- Level 1: Menu Group -->
            <div class="tree-row level-1">
              <span v-if="menu1.children.length > 0 || menu1.actions.length > 0" class="toggle-icon" @click="toggleExpand(menu1.code)">
                {{ isExpanded(menu1.code) ? '▼' : '▶' }}
              </span>
              <span v-else class="toggle-icon-spacer"></span>
              <label class="checkbox-label">
                <input type="checkbox" :checked="isMenu1Checked(menu1)" @change="toggleMenu1(menu1)" />
                <span class="font-bold">{{ menu1.name }}</span>
              </label>
            </div>

            <!-- Level 1 Children Container -->
            <div v-show="isExpanded(menu1.code)" class="level-1-children">
              <!-- Case A: Standalone page menu - render actions directly under it -->
              <template v-if="menu1.isStandalone">
                <div class="tree-row level-2 tier-row">
                  <span class="toggle-icon-spacer"></span>
                  <span class="tier-name muted">{{ $t('permissions.tierActionsOf', { name: menu1.name }) }}</span>
                  <span class="tier-cells">
                    <label class="tier-cell" v-if="tierCodes(menu1, 'edit').length"><input type="checkbox" :checked="tierChecked(menu1, 'edit')" @change="toggleTier(menu1, 'edit')" /> {{ $t('permissions.tierEdit') }} <small>{{ tierCount(menu1, 'edit') }}</small></label>
                    <label class="tier-cell money" v-if="tierCodes(menu1, 'money').length"><input type="checkbox" :checked="tierChecked(menu1, 'money')" @change="toggleTier(menu1, 'money')" /> {{ $t('permissions.tierMoney') }} <small>{{ tierCount(menu1, 'money') }}</small></label>
                  </span>
                </div>
                <div v-for="action in menu1.actions" :key="action.code" class="tree-row level-3">
                  <span class="toggle-icon-spacer"></span>
                  <label class="checkbox-label action-item">
                    <input type="checkbox" :value="action.code" v-model="roleForm.permissions" />
                    <span>{{ action.name }}</span><span v-if="action.tier === 'money'" class="tier-tag money">{{ $t('permissions.tierMoney') }}</span>
                  </label>
                </div>
              </template>

              <!-- Case B: Standard page menu group - render submenus -->
              <template v-else>
                <div v-for="menu2 in menu1.children" :key="menu2.code" class="tree-node-l2">
                  <!-- Level 2: Submenu/Page -->
                  <div class="tree-row level-2">
                    <span v-if="menu2.actions.length > 0" class="toggle-icon" @click="toggleExpand(menu2.code)">
                      {{ isExpanded(menu2.code) ? '▼' : '▶' }}
                    </span>
                    <span v-else class="toggle-icon-spacer"></span>
                    <label class="checkbox-label">
                      <input type="checkbox" :checked="isMenu2Checked(menu2)" @change="toggleMenu2(menu2)" :title="$t('permissions.tierAllOf')" />
                      <span class="font-medium">{{ menu2.name }}</span>
                    </label>
                    <span class="tier-cells">
                      <label class="tier-cell"><input type="checkbox" :checked="roleForm.permissions.includes(menu2.code)" @change="toggleView(menu2)" /> {{ $t('permissions.tierView') }}</label>
                      <label class="tier-cell" :class="{ off: !tierCodes(menu2, 'edit').length }"><input type="checkbox" :disabled="!tierCodes(menu2, 'edit').length" :checked="tierChecked(menu2, 'edit')" @change="toggleTier(menu2, 'edit')" /> {{ $t('permissions.tierEdit') }} <small>{{ tierCount(menu2, 'edit') }}</small></label>
                      <label class="tier-cell money" :class="{ off: !tierCodes(menu2, 'money').length }"><input type="checkbox" :disabled="!tierCodes(menu2, 'money').length" :checked="tierChecked(menu2, 'money')" @change="toggleTier(menu2, 'money')" /> {{ $t('permissions.tierMoney') }} <small>{{ tierCount(menu2, 'money') }}</small></label>
                    </span>
                  </div>

                  <!-- Level 3: Actions -->
                  <div v-show="isExpanded(menu2.code)" class="level-2-children">
                    <div v-for="action in menu2.actions" :key="action.code" class="tree-row level-3">
                      <span class="toggle-icon-spacer"></span>
                      <label class="checkbox-label action-item">
                        <input type="checkbox" :value="action.code" v-model="roleForm.permissions" @change="ensureView(menu2)" />
                        <span>{{ action.name }}</span><span v-if="action.tier === 'money'" class="tier-tag money">{{ $t('permissions.tierMoney') }}</span>
                      </label>
                    </div>
                  </div>
                </div>
              </template>
            </div>
          </div>
        </div>
        <div class="actions">
          <button :disabled="saving" @click="saveRole">{{ $t('permissions.saveRole') }}</button>
          <button class="primary" :disabled="saving" @click="saveRolePermissions">{{ $t('permissions.savePermissions') }}</button>
        </div>
      </div>
    </section>

    <div v-if="roleModal.show" class="modal-overlay" @click.self="roleModal.show=false">
      <div class="modal small-modal">
        <h3>{{ $t('permissions.addRole') }}</h3>
        <label>{{ $t('permissions.roleCode') }}
          <input v-model.trim="roleModal.code" :placeholder="$t('permissions.roleCodePh')" />
        </label>
        <label>{{ $t('permissions.roleName') }}
          <input v-model.trim="roleModal.name" />
        </label>
        <label>{{ $t('permissions.description') }}
          <input v-model.trim="roleModal.description" />
        </label>
        <div v-if="roleModal.error" class="error">{{ roleModal.error }}</div>
        <div class="modal-footer">
          <button @click="roleModal.show=false">{{ $t('common.cancel') }}</button>
          <button class="primary" :disabled="saving" @click="createRole">{{ $t('common.create') }}</button>
        </div>
      </div>
    </div>

    <div v-if="userModal.show" class="modal-overlay" @click.self="userModal.show=false">
      <div class="modal small-modal">
        <h3>{{ $t('permissions.assignRole') }}</h3>
        <p class="muted">{{ userModal.user?.display_name || userModal.user?.username }}</p>
        <label v-for="role in roles" :key="role.id" class="role-check">
          <input type="checkbox" :value="role.id" v-model="userModal.role_ids" />
          <span>{{ role.name }}</span>
          <code>{{ role.code }}</code>
        </label>
        <div class="modal-footer">
          <button @click="userModal.show=false">{{ $t('common.cancel') }}</button>
          <button class="primary" :disabled="saving" @click="saveUserRoles">{{ $t('common.save') }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted, reactive, ref } from 'vue';
import { useI18n } from 'vue-i18n';
import { adminApi } from '../../api/admin';
import { useToast } from '../../toast';

const { t } = useI18n();
const { toast } = useToast();
const permissions = ref([]);
const roles = ref([]);
const users = ref([]);
// 权限闸门审计
const audit = ref({ mode: 'observe', rows: [] });
const auditDays = ref(7);
const auditLoading = ref(false);
async function loadAudit() {
  auditLoading.value = true;
  try { audit.value = await adminApi.permissionAudit(auditDays.value); } catch (e) { audit.value = { mode: 'observe', rows: [] }; }
  finally { auditLoading.value = false; }
}
function permName(code) { const p = permissions.value.find(x => x.code === code); return p ? p.name : code; }
function fmtTime(v) { if (!v) return '—'; const d = new Date(v); return isNaN(d) ? String(v) : d.toLocaleString('zh-CN', { hour12: false }); }
const superHolders = computed(() => users.value.filter(u => (u.roles || []).some(r => r.code === 'super_admin')));
const selectedRole = ref(null);
const saving = ref(false);

const roleForm = reactive({ name: '', description: '', status: 'active', permissions: [] });
const roleModal = reactive({ show: false, code: '', name: '', description: '', error: '' });
const userModal = reactive({ show: false, user: null, role_ids: [] });

// Expanded state manager for the hierarchical tree
const expandedKeys = reactive({});

function isExpanded(key) {
  return !!expandedKeys[key];
}

function toggleExpand(key) {
  expandedKeys[key] = !expandedKeys[key];
}

function expandAll() {
  permissions.value.forEach(p => {
    if (p.type === 'menu') {
      expandedKeys[p.code] = true;
    }
  });
}

function collapseAll() {
  Object.keys(expandedKeys).forEach(k => {
    expandedKeys[k] = false;
  });
}

// Construct Level 1 -> Level 2 -> Level 3 tree structure
const treeData = computed(() => {
  const menu1List = permissions.value.filter(p => p.type === 'menu' && !p.parent_code);
  return menu1List.map(m1 => {
    const children = permissions.value.filter(p => p.type === 'menu' && p.parent_code === m1.code);
    const childrenWithActions = children.map(m2 => {
      const actions = permissions.value.filter(p => p.type === 'action' && p.parent_code === m2.code);
      return { ...m2, actions };
    });
    
    // Check if it's standalone (no submenus but has actions directly under m1)
    const directActions = permissions.value.filter(p => p.type === 'action' && p.parent_code === m1.code);
    
    return {
      ...m1,
      children: childrenWithActions,
      actions: directActions,
      isStandalone: children.length === 0,
    };
  });
});

function selectRole(role) {
  selectedRole.value = role;
  roleForm.name = role.name || '';
  roleForm.description = role.description || '';
  roleForm.status = role.status || 'active';
  roleForm.permissions = [...(role.permissions || [])];
}

// Level 1 (Menu1) Checked / Toggle helpers
function isMenu1Checked(menu1) {
  const codes = getMenu1Codes(menu1);
  if (!codes.length) return false;
  return codes.every(c => roleForm.permissions.includes(c));
}
function toggleMenu1(menu1) {
  const codes = getMenu1Codes(menu1);
  const all = codes.every(c => roleForm.permissions.includes(c));
  if (all) {
    roleForm.permissions = roleForm.permissions.filter(c => !codes.includes(c));
  } else {
    roleForm.permissions = [...new Set([...roleForm.permissions, ...codes])];
  }
}
function getMenu1Codes(menu1) {
  const codes = new Set([menu1.code]);
  for (const m2 of menu1.children) {
    codes.add(m2.code);
    for (const act of m2.actions) {
      codes.add(act.code);
    }
  }
  for (const act of menu1.actions || []) {
    codes.add(act.code);
  }
  return [...codes];
}

// Level 2 (Menu2) Checked / Toggle helpers
function isMenu2Checked(menu2) {
  const codes = getMenu2Codes(menu2);
  if (!codes.length) return false;
  return codes.every(c => roleForm.permissions.includes(c));
}
function toggleMenu2(menu2) {
  const codes = getMenu2Codes(menu2);
  const all = codes.every(c => roleForm.permissions.includes(c));
  if (all) {
    roleForm.permissions = roleForm.permissions.filter(c => !codes.includes(c));
  } else {
    roleForm.permissions = [...new Set([...roleForm.permissions, ...codes])];
  }
}
function getMenu2Codes(menu2) {
  const codes = new Set([menu2.code]);
  for (const act of menu2.actions) {
    codes.add(act.code);
  }
  return [...codes];
}

// ── 三档:查看(菜单码)/ 编辑(普通动作)/ 动钱(真钱高危动作)──
function tierCodes(node, tier) { return (node.actions || []).filter(a => (a.tier || 'edit') === tier).map(a => a.code); }
function tierCount(node, tier) { const codes = tierCodes(node, tier); const on = codes.filter(c => roleForm.permissions.includes(c)).length; return `${on}/${codes.length}`; }
function tierChecked(node, tier) { const codes = tierCodes(node, tier); return codes.length > 0 && codes.every(c => roleForm.permissions.includes(c)); }
function toggleTier(node, tier) {
  const codes = tierCodes(node, tier);
  if (tierChecked(node, tier)) roleForm.permissions = roleForm.permissions.filter(c => !codes.includes(c));
  else roleForm.permissions = [...new Set([...roleForm.permissions, ...codes, ...(node.type === 'menu' ? [node.code, ...(node.parent_code ? [node.parent_code] : [])] : [])])];
}
// 查看:关掉时把该功能下所有动作一并去掉(没有菜单看不见,动作也没意义)
function toggleView(menu2) {
  if (roleForm.permissions.includes(menu2.code)) roleForm.permissions = roleForm.permissions.filter(c => c !== menu2.code && !(menu2.actions || []).some(a => a.code === c));
  else roleForm.permissions = [...new Set([...roleForm.permissions, menu2.code, ...(menu2.parent_code ? [menu2.parent_code] : [])])];
}
function ensureView(menu2) { if (!roleForm.permissions.includes(menu2.code)) roleForm.permissions = [...new Set([...roleForm.permissions, menu2.code, ...(menu2.parent_code ? [menu2.parent_code] : [])])]; }

function selectAllVisible() {
  roleForm.permissions = permissions.value.map(p => p.code);
}
function clearSelected() {
  roleForm.permissions = [];
}

function openCreateRole() {
  Object.assign(roleModal, { show: true, code: '', name: '', description: '', error: '' });
}

async function createRole() {
  saving.value = true;
  roleModal.error = '';
  try {
    await adminApi.createPermissionRole({
      code: roleModal.code,
      name: roleModal.name,
      description: roleModal.description,
    });
    roleModal.show = false;
    await loadAll();
    toast(t('permissions.roleCreated'), 'success');
  } catch (e) {
    roleModal.error = e.message;
  } finally {
    saving.value = false;
  }
}

async function saveRole() {
  if (!selectedRole.value) return;
  saving.value = true;
  try {
    await adminApi.updatePermissionRole(selectedRole.value.id, {
      name: roleForm.name,
      description: roleForm.description,
      status: roleForm.status,
    });
    await loadAll(selectedRole.value.id);
    toast(t('permissions.roleSaved'), 'success');
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    saving.value = false;
  }
}

async function saveRolePermissions() {
  if (!selectedRole.value) return;
  saving.value = true;
  try {
    await adminApi.updateRolePermissions(selectedRole.value.id, roleForm.permissions);
    await loadAll(selectedRole.value.id);
    toast(t('permissions.permSaved'), 'success');
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    saving.value = false;
  }
}

function openUserRoles(user) {
  userModal.show = true;
  userModal.user = user;
  userModal.role_ids = (user.roles || []).map(r => r.id);
}

async function saveUserRoles() {
  saving.value = true;
  try {
    await adminApi.updateUserRoles(userModal.user.id, userModal.role_ids);
    userModal.show = false;
    await loadAll(selectedRole.value?.id);
    toast(t('permissions.roleAssigned'), 'success');
  } catch (e) {
    toast(e.message, 'error');
  } finally {
    saving.value = false;
  }
}

async function loadAll(keepRoleId = null) {
  loadAudit();
  const [tree, roleList, userList] = await Promise.all([
    adminApi.permissionTree(),
    adminApi.permissionRoles(),
    adminApi.permissionUsers(),
  ]);
  permissions.value = tree || [];
  roles.value = roleList || [];
  users.value = userList || [];
  
  // Auto-expand all menus by default
  expandAll();

  const next = roles.value.find(r => r.id === keepRoleId) || roles.value[0] || null;
  if (next) selectRole(next);
}

onMounted(() => {
  loadAll().catch(e => toast(e.message, 'error'));
});
</script>

<style scoped>
.perm-page { display: grid; grid-template-columns: 380px 1fr; gap: 16px; }
.section-head { display:flex; align-items:center; justify-content:space-between; margin-bottom:12px; }
.section-head h2 { margin:0; font-size:16px; }
.role-list { display:flex; gap:8px; flex-wrap:wrap; margin-bottom:14px; }
.role-item { display:flex; align-items:center; justify-content:space-between; gap:18px; min-width:180px; text-align:left; }
.role-item.active { border-color:#2563eb; background:#eff6ff; }
.role-item strong, .role-item small { display:block; }
.role-item small, .muted { color:#64748b; font-size:12px; }
.role-item em { color:#16a34a; font-style:normal; font-size:12px; }
.form-grid { display:grid; grid-template-columns:1fr 140px; gap:10px; }
.wide { grid-column:1/-1; }
.perm-toolbar { display:flex; align-items:center; gap:8px; margin:16px 0 8px; justify-content: space-between; }
.perm-toolbar strong { font-size: 14px; color: #1e293b; }

/* Hierarchical Vertical tree (collapsible, indented) */
.perm-tree {
  display: flex;
  flex-direction: column;
  gap: 4px;
  max-height: 60vh;
  overflow-y: auto;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  padding: 16px;
  background: #ffffff;
}
.tree-row {
  display: flex;
  align-items: center;
  gap: 6px;
  padding: 6px 8px;
  border-radius: 4px;
  transition: background 0.15s ease;
}
.tree-row:hover {
  background: #f8fafc;
}
.level-1 {
  font-weight: 700;
  font-size: 14px;
  color: #1e293b;
  margin-top: 8px;
  background: #f1f5f9;
  border-bottom: 1px solid #e2e8f0;
}
.level-1-children {
  padding-left: 20px;
  display: flex;
  flex-direction: column;
  gap: 2px;
}
.level-2 {
  font-weight: 500;
  font-size: 13px;
  color: #334155;
  margin-top: 4px;
}
.level-2-children {
  padding-left: 24px;
  display: flex;
  flex-direction: column;
  gap: 2px;
}
.level-3 {
  font-size: 13px;
  color: #64748b;
}
.toggle-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 16px;
  height: 16px;
  cursor: pointer;
  color: #64748b;
  font-size: 10px;
  user-select: none;
  transition: background 0.2s ease, color 0.2s ease;
}
.toggle-icon:hover {
  color: #0f172a;
  background: #e2e8f0;
  border-radius: 4px;
}
.toggle-icon-spacer {
  display: inline-block;
  width: 16px;
  height: 16px;
}
.checkbox-label {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  user-select: none;
  font-size: 13px;
  white-space: nowrap;
}
.action-item {
  color: #475569;
}
.action-item:hover {
  color: #0f172a;
}

.actions { display:flex; justify-content:flex-end; gap:8px; margin-top:12px; }
.empty { text-align:center; color:#94a3b8; padding:24px; }
.role-chip { display:inline-block; margin:2px; padding:2px 6px; border-radius:4px; background:#e0e7ff; color:#1e40af; font-size:12px; }
.small-modal { width:min(460px, 92vw); display:grid; gap:10px; }
.error { color:#dc2626; font-size:13px; }
.role-check { display:flex; align-items:center; gap:8px; padding:6px 0; }
.role-check code { margin-left:auto; color:#94a3b8; font-size:11px; }

@media (max-width: 1100px) { .perm-page { grid-template-columns: 1fr; } }
.super-warn { margin: 0 0 10px; padding: 8px 12px; border-radius: 8px; background: #fef3c7; color: #92400e; font-size: 13px; }
.super-note { margin: 0 0 10px; padding: 6px 12px; border-radius: 8px; background: #f0fdfa; color: #0f766e; font-size: 12px; }
.audit-panel .data-table td { vertical-align: top; }
/* 审计面板横跨整行;用户列表放窄列,角色权限编辑器放宽列,三档勾选不再被截 */
.audit-panel { grid-column: 1 / -1; }
.tree-row.level-2 { flex-wrap: wrap; row-gap: 4px; }
.tier-legend { display:flex; gap:16px; flex-wrap:wrap; font-size:12px; color:#64748b; background:#f8fafc; border:1px solid #e2e8f0; border-radius:8px; padding:8px 12px; margin-bottom:8px; }
.tier-legend b { color:#0f172a; margin-right:4px; }
.tier-legend .money b { color:#b45309; }
.tier-cells { margin-left:auto; display:flex; gap:14px; align-items:center; }
.tier-cell { display:inline-flex; align-items:center; gap:4px; font-size:12px; color:#334155; cursor:pointer; white-space:nowrap; }
.tier-cell small { color:#94a3b8; }
.tier-cell.money { color:#b45309; }
.tier-cell.off { opacity:.35; cursor:default; }
.tier-row { justify-content:flex-start; }
.tier-name { font-size:12px; }
.tier-tag { font-size:10px; padding:1px 6px; border-radius:999px; margin-left:6px; background:#fef3c7; color:#b45309; }
.tree-row.level-2 { display:flex; align-items:center; }
</style>
