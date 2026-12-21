<template>
  <div class="docs-public-page">
    <div class="docs-public-header">
      <div>
        <div class="docs-public-brand">Elitepay</div>
        <div class="hint">{{ $t('docsPublic.title') }}</div>
      </div>
      <div class="docs-public-header-actions">
        <LanguageSwitcher />
        <div v-if="doc" class="docs-public-meta">
          <span class="status" :data-status="doc.status">{{ doc.status }}</span>
          <span class="docs-public-version">v{{ doc.version }}</span>
        </div>
      </div>
    </div>

    <div v-if="loading" class="panel docs-public-panel">{{ $t('docsPublic.loading') }}</div>
    <div v-else-if="error" class="panel docs-public-panel error-state">{{ error }}</div>
    <div v-else-if="doc" class="panel docs-public-panel">
      <div class="docs-public-title-row">
        <h1>{{ doc.title }}</h1>
        <span class="docs-public-lang-pill">{{ currentLangLabel }}</span>
      </div>
      <div class="docs-public-subtitle">
        <span>{{ $t('docsPublic.slug') }} <code>{{ doc.slug }}</code></span>
        <span>{{ $t('docsPublic.version') }} {{ doc.version }}</span>
        <span>{{ $t('docsPublic.published') }} {{ fmtDate(doc.published_at) }}</span>
      </div>
      <div class="markdown-preview docs-public-content" v-html="html"></div>
    </div>
    <div v-else class="panel docs-public-panel">{{ $t('docsPublic.noDocument') }}</div>
  </div>
</template>

<script setup>
import { computed, ref, watch } from 'vue';
import { useI18n } from 'vue-i18n';
import { useRoute } from 'vue-router';
import { publicApi } from '../../api/public.js';
import LanguageSwitcher from '../../components/LanguageSwitcher.vue';
import { renderMarkdown } from '../../utils/markdown.js';

const route = useRoute();
const { locale, t } = useI18n();
const doc = ref(null);
const loading = ref(false);
const error = ref('');

const isZh = computed(() => String(locale.value || 'en-US').toLowerCase() === 'zh-cn');
const contentMarkdown = computed(() => {
  const zh = String(doc.value?.content_markdown_zh || '').trim();
  const en = String(doc.value?.content_markdown || '').trim();
  if (isZh.value && zh) return zh;
  return en;
});
const html = computed(() => renderMarkdown(contentMarkdown.value));
const currentLangLabel = computed(() => (isZh.value ? t('docsPublic.chinese') : t('docsPublic.english')));

function fmtDate(value) {
  return value ? new Date(value).toLocaleString() : '—';
}

async function load() {
  loading.value = true;
  error.value = '';
  try {
    const slug = String(route.params.slug || '').trim();
    doc.value = slug ? await publicApi.apiDocBySlug(slug) : await publicApi.apiDocLatest();
  } catch (e) {
    doc.value = null;
    error.value = e.message;
  } finally {
    loading.value = false;
  }
}

watch(() => route.params.slug, load, { immediate: true });
</script>
