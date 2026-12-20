// apps/admin-dashboard/src/app/(dashboard)/settings/AdminUsersTab.tsx - BULLETPROOF
'use client';

import { useState, useEffect } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import { Badge } from '@/components/ui/badge';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import {
  Dialog,
  DialogContent,
  DialogDescription,
  DialogFooter,
  DialogHeader,
  DialogTitle,
} from '@/components/ui/dialog';
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from '@/components/ui/select';
import { Switch } from '@/components/ui/switch';
import { Avatar, AvatarFallback } from '@/components/ui/avatar';
import { adminUsersService } from '@/services/admin-users.service';
import { formatRelativeTime } from '@/lib/utils';
import { toast } from 'sonner';
import { 
  UserPlus, 
  Edit, 
  Lock, 
  Trash2, 
  Shield, 
  ShieldCheck,
  Activity,
} from 'lucide-react';

// ✅ Define interfaces locally to avoid import issues
interface AdminUser {
  id: string;
  email: string;
  phone: string;
  firstName: string;
  lastName: string;
  role: 'ADMIN' | 'SUPER_ADMIN';
  isActive: boolean;
  emailVerified: boolean;
  phoneVerified: boolean;
  lastLoginAt: string | null;
  createdAt: string;
  updatedAt: string;
}

interface AdminStats {
  totalAdmins: number;
  activeAdmins: number;
  inactiveAdmins: number;
  superAdmins: number;
  regularAdmins: number;
  recentLogins: number;
}

export default function AdminUsersTab() {
  const [admins, setAdmins] = useState<AdminUser[]>([]);
  const [stats, setStats] = useState<AdminStats | null>(null);
  const [isLoading, setIsLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);
  const [newPassword, setNewPassword] = useState('');

  const [dialog, setDialog] = useState<{
    isOpen: boolean;
    mode: 'create' | 'edit' | 'password' | 'delete';
    admin: Partial<AdminUser>;
  }>({ isOpen: false, mode: 'create', admin: {} });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    setIsLoading(true);
    setError(null);
    
    try {
      console.log('🔍 Loading admin users...');
      
      const [adminsResponse, statsResponse] = await Promise.all([
        adminUsersService.getAllAdmins().catch(err => {
          console.error('❌ getAllAdmins failed:', err);
          return null;
        }),
        adminUsersService.getAdminStats().catch(err => {
          console.error('❌ getAdminStats failed:', err);
          return null;
        }),
      ]);
      
      console.log('📦 Raw admins response:', adminsResponse);
      console.log('📦 Raw stats response:', statsResponse);
      
      // ✅ BULLETPROOF: Handle all possible response structures
      let adminsArray: AdminUser[] = [];
      
      if (adminsResponse === null || adminsResponse === undefined) {
        console.warn('⚠️ Admins response is null/undefined');
        adminsArray = [];
      } else if (Array.isArray(adminsResponse)) {
        console.log('✅ Response is direct array');
        adminsArray = adminsResponse;
      } else if (typeof adminsResponse === 'object') {
        // Try different possible structures
        if (Array.isArray(adminsResponse.data)) {
          console.log('✅ Found array at response.data');
          adminsArray = adminsResponse.data;
        } else if (adminsResponse.admins && Array.isArray(adminsResponse.admins)) {
          console.log('✅ Found array at response.admins');
          adminsArray = adminsResponse.admins;
        } else if (adminsResponse.users && Array.isArray(adminsResponse.users)) {
          console.log('✅ Found array at response.users');
          adminsArray = adminsResponse.users;
        } else {
          console.error('❌ Cannot find array in response object:', Object.keys(adminsResponse));
          adminsArray = [];
        }
      } else {
        console.error('❌ Unexpected response type:', typeof adminsResponse);
        adminsArray = [];
      }
      
      console.log('✅ Final admins array:', adminsArray);
      console.log('✅ Array length:', adminsArray.length);
      
      setAdmins(adminsArray);
      setStats(statsResponse);
      
      if (adminsArray.length === 0) {
        setError('No admin users found or endpoint error');
      }
    } catch (error) {
      console.error('💥 Load data fatal error:', error);
      setError('Failed to load admin users');
      toast.error('Failed to load admin users');
      setAdmins([]);
      setStats(null);
    } finally {
      setIsLoading(false);
    }
  };

  const handleCreateAdmin = async () => {
    try {
      if (!dialog.admin.email || !dialog.admin.password || !dialog.admin.firstName || !dialog.admin.lastName || !dialog.admin.phone) {
        toast.error('Please fill all required fields');
        return;
      }
      
      await adminUsersService.createAdmin({
        email: dialog.admin.email,
        phone: dialog.admin.phone,
        firstName: dialog.admin.firstName,
        lastName: dialog.admin.lastName,
        password: dialog.admin.password,
        role: dialog.admin.role || 'ADMIN',
      });
      toast.success('Admin created successfully');
      loadData();
      setDialog({ isOpen: false, mode: 'create', admin: {} });
    } catch (error: any) {
      console.error('Create admin error:', error);
      toast.error(error?.response?.data?.message || 'Failed to create admin');
    }
  };

  const handleUpdateAdmin = async () => {
    try {
      if (!dialog.admin.id) return;
      
      await adminUsersService.updateAdmin(dialog.admin.id, {
        email: dialog.admin.email,
        phone: dialog.admin.phone,
        firstName: dialog.admin.firstName,
        lastName: dialog.admin.lastName,
        role: dialog.admin.role,
      });
      toast.success('Admin updated successfully');
      loadData();
      setDialog({ isOpen: false, mode: 'create', admin: {} });
    } catch (error: any) {
      console.error('Update admin error:', error);
      toast.error(error?.response?.data?.message || 'Failed to update admin');
    }
  };

  const handleResetPassword = async () => {
    try {
      if (!dialog.admin.id || !newPassword) {
        toast.error('Please enter a new password');
        return;
      }
      
      await adminUsersService.resetAdminPassword(dialog.admin.id, newPassword);
      toast.success('Password reset successfully');
      setDialog({ isOpen: false, mode: 'create', admin: {} });
      setNewPassword('');
    } catch (error: any) {
      console.error('Reset password error:', error);
      toast.error(error?.response?.data?.message || 'Failed to reset password');
    }
  };

  const handleToggleStatus = async (id: string, isActive: boolean) => {
    try {
      await adminUsersService.toggleAdminStatus(id, isActive);
      toast.success(`Admin ${isActive ? 'activated' : 'deactivated'}`);
      loadData();
    } catch (error: any) {
      console.error('Toggle status error:', error);
      toast.error(error?.response?.data?.message || 'Failed to update status');
    }
  };

  const handleDeleteAdmin = async () => {
    try {
      if (!dialog.admin.id) return;
      
      await adminUsersService.deleteAdmin(dialog.admin.id);
      toast.success('Admin deleted successfully');
      loadData();
      setDialog({ isOpen: false, mode: 'create', admin: {} });
    } catch (error: any) {
      console.error('Delete admin error:', error);
      toast.error(error?.response?.data?.message || 'Failed to delete admin');
    }
  };

  const getRoleConfig = (role: string) => {
    switch (role) {
      case 'SUPER_ADMIN': return { badge: 'default' as const, icon: ShieldCheck, color: 'bg-purple-100 text-purple-800' };
      case 'ADMIN': return { badge: 'secondary' as const, icon: Shield, color: 'bg-blue-100 text-blue-800' };
      default: return { badge: 'outline' as const, icon: Shield, color: 'bg-gray-100 text-gray-800' };
    }
  };

  const getInitials = (first: string, last: string) => {
    return `${first?.[0] || ''}${last?.[0] || ''}`.toUpperCase();
  };

  return (
    <div className="space-y-6">
      {/* Debug Info - Remove after fixing */}
      {error && (
        <div className="bg-red-50 border border-red-200 rounded-lg p-4">
          <p className="text-red-800 font-medium">⚠️ {error}</p>
          <p className="text-red-600 text-sm mt-1">Check browser console for details</p>
        </div>
      )}

      {/* Stats */}
      {stats && (
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6">
          <Card>
            <CardHeader className="pb-4">
              <CardTitle className="text-sm font-medium text-gray-600">Total Admins</CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-3xl font-bold text-gray-900">{stats.totalAdmins || 0}</p>
            </CardContent>
          </Card>
          <Card>
            <CardHeader className="pb-4">
              <CardTitle className="text-sm font-medium text-gray-600">Active</CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-3xl font-bold text-green-600">{stats.activeAdmins || 0}</p>
            </CardContent>
          </Card>
          <Card>
            <CardHeader className="pb-4">
              <CardTitle className="text-sm font-medium text-gray-600">Super Admins</CardTitle>
            </CardHeader>
            <CardContent>
              <p className="text-3xl font-bold text-purple-600">{stats.superAdmins || 0}</p>
            </CardContent>
          </Card>
        </div>
      )}

      {/* Admin List */}
      <Card>
        <CardHeader className="flex flex-row items-center justify-between">
          <CardTitle>Admin Users</CardTitle>
          <Button onClick={() => setDialog({ isOpen: true, mode: 'create', admin: {} })}>
            <UserPlus className="w-4 h-4 mr-2" />
            Add Admin
          </Button>
        </CardHeader>
        <CardContent>
          <div className="rounded-lg border overflow-hidden">
            <Table>
              <TableHeader>
                <TableRow className="bg-gray-50">
                  <TableHead>Admin</TableHead>
                  <TableHead>Role</TableHead>
                  <TableHead>Last Active</TableHead>
                  <TableHead>Status</TableHead>
                  <TableHead className="text-right">Actions</TableHead>
                </TableRow>
              </TableHeader>
              <TableBody>
                {isLoading ? (
                  <TableRow>
                    <TableCell colSpan={5} className="text-center py-12">
                      <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary mx-auto mb-2"></div>
                      <p className="text-sm text-gray-500">Loading admin users...</p>
                    </TableCell>
                  </TableRow>
                ) : admins.length === 0 ? (
                  <TableRow>
                    <TableCell colSpan={5} className="text-center py-12 text-gray-500">
                      <p className="mb-2">No admin users found</p>
                      <Button 
                        variant="outline" 
                        size="sm"
                        onClick={loadData}
                      >
                        Retry
                      </Button>
                    </TableCell>
                  </TableRow>
                ) : (
                  admins.map((admin) => {
                    const roleConfig = getRoleConfig(admin.role);
                    const RoleIcon = roleConfig.icon;

                    return (
                      <TableRow key={admin.id} className="hover:bg-gray-50">
                        <TableCell>
                          <div className="flex items-center gap-3">
                            <Avatar>
                              <AvatarFallback>
                                {getInitials(admin.firstName, admin.lastName)}
                              </AvatarFallback>
                            </Avatar>
                            <div>
                              <p className="font-medium">
                                {admin.firstName} {admin.lastName}
                              </p>
                              <p className="text-sm text-gray-500">{admin.email}</p>
                            </div>
                          </div>
                        </TableCell>
                        <TableCell>
                          <Badge variant={roleConfig.badge} className={roleConfig.color}>
                            <RoleIcon className="w-3 h-3 mr-1" />
                            {admin.role.replace('_', ' ')}
                          </Badge>
                        </TableCell>
                        <TableCell className="text-sm text-gray-600">
                          {admin.lastLoginAt ? formatRelativeTime(admin.lastLoginAt) : 'Never'}
                        </TableCell>
                        <TableCell>
                          <div className="flex items-center gap-2">
                            <Switch
                              checked={admin.isActive}
                              onCheckedChange={(checked) => handleToggleStatus(admin.id, checked)}
                            />
                            <span className="text-sm">{admin.isActive ? 'Active' : 'Inactive'}</span>
                          </div>
                        </TableCell>
                        <TableCell className="text-right">
                          <div className="flex items-center justify-end gap-2">
                            <Button
                              variant="ghost"
                              size="sm"
                              onClick={() => setDialog({ isOpen: true, mode: 'edit', admin })}
                            >
                              <Edit className="w-4 h-4" />
                            </Button>
                            <Button
                              variant="ghost"
                              size="sm"
                              onClick={() => setDialog({ isOpen: true, mode: 'password', admin })}
                            >
                              <Lock className="w-4 h-4" />
                            </Button>
                            <Button
                              variant="ghost"
                              size="sm"
                              className="text-red-600 hover:text-red-700"
                              onClick={() => setDialog({ isOpen: true, mode: 'delete', admin })}
                            >
                              <Trash2 className="w-4 h-4" />
                            </Button>
                          </div>
                        </TableCell>
                      </TableRow>
                    );
                  })
                )}
              </TableBody>
            </Table>
          </div>
        </CardContent>
      </Card>

      {/* Dialogs - Same as before */}
      <Dialog open={dialog.isOpen} onOpenChange={(open) => !open && setDialog({ isOpen: false, mode: 'create', admin: {} })}>
        <DialogContent className="max-w-md">
          <DialogHeader>
            <DialogTitle>
              {dialog.mode === 'create' && 'Create New Admin'}
              {dialog.mode === 'edit' && 'Edit Admin'}
              {dialog.mode === 'password' && 'Reset Password'}
              {dialog.mode === 'delete' && 'Delete Admin'}
            </DialogTitle>
            {dialog.mode !== 'delete' && (
              <DialogDescription>
                {dialog.mode === 'create' && 'Add a new administrator to the platform'}
                {dialog.mode === 'edit' && 'Update administrator details'}
                {dialog.mode === 'password' && 'Set a new password for this admin'}
              </DialogDescription>
            )}
          </DialogHeader>

          <div className="space-y-4 py-4">
            {dialog.mode === 'delete' ? (
              <div className="text-center py-8">
                <div className="w-16 h-16 rounded-full bg-red-100 flex items-center justify-center mx-auto mb-4">
                  <Trash2 className="w-8 h-8 text-red-600" />
                </div>
                <p className="text-lg font-medium">Are you sure?</p>
                <p className="text-sm text-gray-500 mt-2">
                  This action cannot be undone. This admin will lose all access.
                </p>
              </div>
            ) : (
              <>
                {(dialog.mode === 'create' || dialog.mode === 'edit') && (
                  <>
                    <div className="grid grid-cols-2 gap-4">
                      <div>
                        <Label>First Name</Label>
                        <Input
                          value={dialog.admin.firstName || ''}
                          onChange={(e) =>
                            setDialog({
                              ...dialog,
                              admin: { ...dialog.admin, firstName: e.target.value },
                            })
                          }
                        />
                      </div>
                      <div>
                        <Label>Last Name</Label>
                        <Input
                          value={dialog.admin.lastName || ''}
                          onChange={(e) =>
                            setDialog({
                              ...dialog,
                              admin: { ...dialog.admin, lastName: e.target.value },
                            })
                          }
                        />
                      </div>
                    </div>
                    <div>
                      <Label>Email</Label>
                      <Input
                        type="email"
                        value={dialog.admin.email || ''}
                        onChange={(e) =>
                          setDialog({
                            ...dialog,
                            admin: { ...dialog.admin, email: e.target.value },
                          })
                        }
                      />
                    </div>
                    <div>
                      <Label>Phone</Label>
                      <Input
                        type="tel"
                        value={dialog.admin.phone || ''}
                        onChange={(e) =>
                          setDialog({
                            ...dialog,
                            admin: { ...dialog.admin, phone: e.target.value },
                          })
                        }
                      />
                    </div>
                    <div>
                      <Label>Role</Label>
                      <Select
                        value={dialog.admin.role}
                        onValueChange={(value) =>
                          setDialog({
                            ...dialog,
                            admin: { ...dialog.admin, role: value as 'ADMIN' | 'SUPER_ADMIN' },
                          })
                        }
                      >
                        <SelectTrigger>
                          <SelectValue placeholder="Select role" />
                        </SelectTrigger>
                        <SelectContent>
                          <SelectItem value="SUPER_ADMIN">Super Admin</SelectItem>
                          <SelectItem value="ADMIN">Admin</SelectItem>
                        </SelectContent>
                      </Select>
                    </div>
                    {dialog.mode === 'create' && (
                      <div>
                        <Label>Initial Password</Label>
                        <Input
                          type="password"
                          value={dialog.admin.password || ''}
                          onChange={(e) =>
                            setDialog({
                              ...dialog,
                              admin: { ...dialog.admin, password: e.target.value },
                            })
                          }
                        />
                      </div>
                    )}
                  </>
                )}

                {dialog.mode === 'password' && (
                  <div className="space-y-4">
                    <div className="text-center py-4">
                      <Lock className="w-16 h-16 mx-auto mb-4 text-gray-400" />
                      <p className="text-sm text-gray-600 mb-4">
                        Set a new password for {dialog.admin.email}
                      </p>
                    </div>
                    <div>
                      <Label>New Password</Label>
                      <Input
                        type="password"
                        value={newPassword}
                        onChange={(e) => setNewPassword(e.target.value)}
                        placeholder="Enter new password"
                      />
                    </div>
                  </div>
                )}
              </>
            )}
          </div>

          <DialogFooter>
            <Button 
              variant="outline" 
              onClick={() => {
                setDialog({ isOpen: false, mode: 'create', admin: {} });
                setNewPassword('');
              }}
            >
              Cancel
            </Button>
            <Button
              variant={dialog.mode === 'delete' ? 'destructive' : 'default'}
              onClick={() => {
                if (dialog.mode === 'create') handleCreateAdmin();
                else if (dialog.mode === 'edit') handleUpdateAdmin();
                else if (dialog.mode === 'password') handleResetPassword();
                else if (dialog.mode === 'delete') handleDeleteAdmin();
              }}
            >
              {dialog.mode === 'create' && 'Create Admin'}
              {dialog.mode === 'edit' && 'Save Changes'}
              {dialog.mode === 'password' && 'Reset Password'}
              {dialog.mode === 'delete' && 'Delete Admin'}
            </Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>
    </div>
  );
}