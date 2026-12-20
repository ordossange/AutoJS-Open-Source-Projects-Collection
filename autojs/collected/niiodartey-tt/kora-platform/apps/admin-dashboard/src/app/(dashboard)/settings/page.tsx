// apps/admin-dashboard/src/app/(dashboard)/settings/page.tsx - FULLY FIXED
'use client';

import { useEffect, useState } from 'react';
import { Card, CardContent, CardHeader, CardTitle } from '@/components/ui/card';
import { Button } from '@/components/ui/button';
import { Badge } from '@/components/ui/badge';
import { Input } from '@/components/ui/input';
import { Label } from '@/components/ui/label';
import { Tabs, TabsContent, TabsList, TabsTrigger } from '@/components/ui/tabs';
import { Textarea } from '@/components/ui/textarea';
import { Switch } from '@/components/ui/switch';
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
import {
  Settings as SettingsIcon,
  Flag,
  Calculator,
  Bell,
  Plus,
  Edit,
  Trash2,
  Shield,
} from 'lucide-react';
import {
  settingsService,
  FeatureFlag,
  FeeConfiguration,
  NotificationTemplate,
} from '@/services/settings.service';
import { toast } from 'sonner';
import AdminUsersTab from './AdminUsersTab';

const formatCurrency = (amount: number | string) => {
  const num = typeof amount === 'string' ? parseFloat(amount) : amount;
  return `GH₵${num.toFixed(2)}`;
};

export default function SettingsPage() {
  const [flags, setFlags] = useState<FeatureFlag[]>([]);
  const [fees, setFees] = useState<any>(null); // Changed to any to handle backend response
  const [templates, setTemplates] = useState<NotificationTemplate[]>([]);
  const [isLoading, setIsLoading] = useState(true);

  const [flagDialog, setFlagDialog] = useState<{
    isOpen: boolean;
    flag: Partial<FeatureFlag>;
  }>({ isOpen: false, flag: {} });

  const [feeDialog, setFeeDialog] = useState(false);

  const [templateDialog, setTemplateDialog] = useState<{
    isOpen: boolean;
    template: Partial<NotificationTemplate>;
  }>({ isOpen: false, template: {} });

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    setIsLoading(true);
    try {
      const [flagsData, feesData, templatesData] = await Promise.all([
        settingsService.getFeatureFlags(),
        settingsService.getFeeConfig(), // ✅ FIXED: Changed from getFeeConfigurations()
        settingsService.getNotificationTemplates(),
      ]);
      setFlags(flagsData);
      setFees(feesData);
      setTemplates(templatesData);
    } catch (error) {
      console.error('Settings load error:', error);
      toast.error('Failed to load settings');
    } finally {
      setIsLoading(false);
    }
  };

  const handleToggleFlag = async (id: string, enabled: boolean) => {
    try {
      await settingsService.updateFeatureFlag(id, { isEnabled: enabled }); // ✅ FIXED: Proper payload
      toast.success('Feature flag updated');
      loadData();
    } catch (error) {
      toast.error('Failed to update flag');
    }
  };

  const handleSaveFlag = async () => {
    try {
      if (flagDialog.flag.id) {
        await settingsService.updateFeatureFlag(flagDialog.flag.id, { isEnabled: flagDialog.flag.isEnabled });
      } else {
        await settingsService.createFeatureFlag({
          key: flagDialog.flag.key!,
          isEnabled: flagDialog.flag.isEnabled || false,
          description: flagDialog.flag.description
        });
      }
      toast.success('Feature flag saved');
      loadData();
      setFlagDialog({ isOpen: false, flag: {} });
    } catch (error) {
      toast.error('Failed to save flag');
    }
  };

  const handleSaveFees = async (updatedFees: any) => {
    try {
      await settingsService.updateFeeConfig(updatedFees);
      toast.success('Fee configuration updated');
      loadData();
      setFeeDialog(false);
    } catch (error) {
      toast.error('Failed to update fees');
    }
  };

  const handleSaveTemplate = async () => {
    try {
      if (templateDialog.template.id) {
        // ✅ FIXED: Proper method signature
        await settingsService.updateNotificationTemplate(
          templateDialog.template.id,
          {
            subject: templateDialog.template.subject,
            body: templateDialog.template.body,
            isActive: templateDialog.template.isActive
          }
        );
      } else {
        await settingsService.createNotificationTemplate({
          code: templateDialog.template.code!,
          channel: templateDialog.template.channel!,
          language: templateDialog.template.language || 'en',
          subject: templateDialog.template.subject,
          body: templateDialog.template.body!,
          isActive: templateDialog.template.isActive !== false
        });
      }
      toast.success('Template saved');
      loadData();
      setTemplateDialog({ isOpen: false, template: {} });
    } catch (error) {
      toast.error('Failed to save template');
    }
  };

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-3xl font-bold text-gray-900">Platform Settings</h1>
        <p className="text-gray-500 mt-1">Manage feature flags, fees, notifications, and admin users</p>
      </div>

      <Tabs defaultValue="features" className="space-y-6">
        <TabsList className="grid grid-cols-4 w-full max-w-3xl">
          <TabsTrigger value="features" className="flex items-center gap-2">
            <Flag className="w-4 h-4" />
            Features
          </TabsTrigger>
          <TabsTrigger value="fees" className="flex items-center gap-2">
            <Calculator className="w-4 h-4" />
            Fees
          </TabsTrigger>
          <TabsTrigger value="notifications" className="flex items-center gap-2">
            <Bell className="w-4 h-4" />
            Notifications
          </TabsTrigger>
          <TabsTrigger value="admins" className="flex items-center gap-2">
            <Shield className="w-4 h-4" />
            Admins
          </TabsTrigger>
        </TabsList>

        {/* Feature Flags Tab */}
        <TabsContent value="features">
          <Card>
            <CardHeader className="flex flex-row items-center justify-between">
              <CardTitle>Feature Flags</CardTitle>
              <Button onClick={() => setFlagDialog({ isOpen: true, flag: { isEnabled: true } })}>
                <Plus className="w-4 h-4 mr-2" />
                Add Flag
              </Button>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                {flags.map((flag) => (
                  <div key={flag.id} className="flex items-center justify-between p-4 rounded-lg border hover:bg-gray-50">
                    <div>
                      <p className="font-medium">{flag.key}</p>
                      <p className="text-sm text-gray-500">{flag.description}</p>
                    </div>
                    <Switch
                      checked={flag.isEnabled}
                      onCheckedChange={(checked) => handleToggleFlag(flag.id, checked)}
                    />
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Fees Tab - ✅ FIXED: Using correct backend properties */}
        <TabsContent value="fees">
          <Card>
            <CardHeader className="flex flex-row items-center justify-between">
              <CardTitle>Platform Fee Configuration</CardTitle>
              <Button onClick={() => setFeeDialog(true)} disabled={!fees}>
                <Edit className="w-4 h-4 mr-2" />
                Edit Fees
              </Button>
            </CardHeader>
            <CardContent>
              {!fees ? (
                <p className="text-center text-gray-500 py-8">Loading fee configuration...</p>
              ) : (
                <div className="space-y-6">
                  <div className="grid grid-cols-1 md:grid-cols-2 gap-6">
                    <div className="space-y-4">
                      <div>
                        <p className="text-sm text-gray-600">Fee Type</p>
                        <p className="text-lg font-semibold">{fees.feeType || 'ESCROW'}</p>
                      </div>
                      <div>
                        <p className="text-sm text-gray-600">Percentage</p>
                        <p className="text-2xl font-bold">{fees.percentage ? `${parseFloat(fees.percentage)}%` : 'N/A'}</p>
                      </div>
                      <div>
                        <p className="text-sm text-gray-600">Minimum Amount</p>
                        <p className="text-2xl font-bold">{fees.minAmount ? formatCurrency(fees.minAmount) : 'N/A'}</p>
                      </div>
                    </div>
                    <div className="space-y-4">
                      <div>
                        <p className="text-sm text-gray-600">Currency</p>
                        <p className="text-lg font-semibold">{fees.currency || 'GHS'}</p>
                      </div>
                      <div>
                        <p className="text-sm text-gray-600">Maximum Amount</p>
                        <p className="text-2xl font-bold">{fees.maxAmount ? formatCurrency(fees.maxAmount) : 'N/A'}</p>
                      </div>
                      <div>
                        <p className="text-sm text-gray-600">VAT Rate</p>
                        <p className="text-2xl font-bold">{fees.vatRate ? `${parseFloat(fees.vatRate)}%` : 'N/A'}</p>
                      </div>
                    </div>
                  </div>

                  {fees.description && (
                    <div className="pt-4 border-t">
                      <p className="text-sm text-gray-600">Description</p>
                      <p className="text-sm mt-1">{fees.description}</p>
                    </div>
                  )}

                  <div className="pt-4 border-t flex items-center justify-between">
                    <div>
                      <p className="text-sm text-gray-600">Status</p>
                      <Badge variant={fees.isActive ? 'default' : 'secondary'} className="mt-1">
                        {fees.isActive ? 'Active' : 'Inactive'}
                      </Badge>
                    </div>
                    <div className="text-right">
                      <p className="text-sm text-gray-600">Effective From</p>
                      <p className="text-sm font-medium mt-1">
                        {fees.effectiveFrom ? new Date(fees.effectiveFrom).toLocaleDateString() : 'N/A'}
                      </p>
                    </div>
                  </div>
                </div>
              )}
            </CardContent>
          </Card>
        </TabsContent>

        {/* Notifications Tab */}
        <TabsContent value="notifications">
          <Card>
            <CardHeader className="flex flex-row items-center justify-between">
              <CardTitle>Notification Templates</CardTitle>
              <Button onClick={() => setTemplateDialog({ isOpen: true, template: { isActive: true, language: 'en' } })}>
                <Plus className="w-4 h-4 mr-2" />
                Add Template
              </Button>
            </CardHeader>
            <CardContent>
              <div className="space-y-4">
                {templates.map((template) => (
                  <div key={template.id} className="p-4 rounded-lg border hover:bg-gray-50">
                    <div className="flex items-center justify-between mb-3">
                      <div>
                        <p className="font-medium">{template.code}</p>
                        <p className="text-sm text-gray-500">{template.channel}</p>
                      </div>
                      <div className="flex items-center gap-3">
                        <Switch checked={template.isActive} />
                        <Button
                          variant="ghost"
                          size="sm"
                          onClick={() => setTemplateDialog({ isOpen: true, template })}
                        >
                          <Edit className="w-4 h-4" />
                        </Button>
                      </div>
                    </div>
                    <p className="text-sm text-gray-600">{template.subject}</p>
                  </div>
                ))}
              </div>
            </CardContent>
          </Card>
        </TabsContent>

        {/* Admin Users Tab */}
        <TabsContent value="admins">
          <AdminUsersTab />
        </TabsContent>
      </Tabs>

      {/* Feature Flag Dialog */}
      <Dialog open={flagDialog.isOpen} onOpenChange={(open) => !open && setFlagDialog({ isOpen: false, flag: {} })}>
        <DialogContent>
          <DialogHeader>
            <DialogTitle>{flagDialog.flag.id ? 'Edit' : 'Create'} Feature Flag</DialogTitle>
          </DialogHeader>
          <div className="space-y-4">
            <div>
              <Label>Key</Label>
              <Input
                value={flagDialog.flag.key || ''}
                onChange={(e) => setFlagDialog({ ...flagDialog, flag: { ...flagDialog.flag, key: e.target.value } })}
              />
            </div>
            <div>
              <Label>Description</Label>
              <Textarea
                value={flagDialog.flag.description || ''}
                onChange={(e) => setFlagDialog({ ...flagDialog, flag: { ...flagDialog.flag, description: e.target.value } })}
              />
            </div>
            <div className="flex items-center gap-2">
              <Switch
                checked={flagDialog.flag.isEnabled || false}
                onCheckedChange={(checked) => setFlagDialog({ ...flagDialog, flag: { ...flagDialog.flag, isEnabled: checked } })}
              />
              <Label>Enabled</Label>
            </div>
          </div>
          <DialogFooter>
            <Button variant="outline" onClick={() => setFlagDialog({ isOpen: false, flag: {} })}>
              Cancel
            </Button>
            <Button onClick={handleSaveFlag}>Save</Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>

      {/* Fee Config Dialog - ✅ FIXED: Using correct properties */}
      <Dialog open={feeDialog} onOpenChange={setFeeDialog}>
        <DialogContent>
          <DialogHeader>
            <DialogTitle>Edit Fee Configuration</DialogTitle>
            <DialogDescription>Update platform fee settings</DialogDescription>
          </DialogHeader>
          {fees && (
            <div className="space-y-4">
              <div>
                <Label>Percentage (%)</Label>
                <Input
                  type="number"
                  step="0.01"
                  value={fees.percentage || ''}
                  onChange={(e) => setFees({ ...fees, percentage: e.target.value })}
                />
              </div>
              <div>
                <Label>Minimum Amount (GH₵)</Label>
                <Input
                  type="number"
                  step="0.01"
                  value={fees.minAmount || ''}
                  onChange={(e) => setFees({ ...fees, minAmount: e.target.value })}
                />
              </div>
              <div>
                <Label>Maximum Amount (GH₵)</Label>
                <Input
                  type="number"
                  step="0.01"
                  value={fees.maxAmount || ''}
                  onChange={(e) => setFees({ ...fees, maxAmount: e.target.value })}
                />
              </div>
              <div>
                <Label>VAT Rate (%)</Label>
                <Input
                  type="number"
                  step="0.01"
                  value={fees.vatRate || ''}
                  onChange={(e) => setFees({ ...fees, vatRate: e.target.value })}
                />
              </div>
            </div>
          )}
          <DialogFooter>
            <Button variant="outline" onClick={() => setFeeDialog(false)}>
              Cancel
            </Button>
            <Button onClick={() => fees && handleSaveFees(fees)}>Save Changes</Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>

      {/* Template Dialog */}
      <Dialog open={templateDialog.isOpen} onOpenChange={(open) => !open && setTemplateDialog({ isOpen: false, template: {} })}>
        <DialogContent className="max-w-2xl">
          <DialogHeader>
            <DialogTitle>{templateDialog.template.id ? 'Edit' : 'Create'} Notification Template</DialogTitle>
          </DialogHeader>
          <div className="space-y-4">
            <div>
              <Label>Code</Label>
              <Input
                value={templateDialog.template.code || ''}
                onChange={(e) => setTemplateDialog({ ...templateDialog, template: { ...templateDialog.template, code: e.target.value } })}
              />
            </div>
            <div>
              <Label>Channel</Label>
              <Select
                value={templateDialog.template.channel}
                onValueChange={(value) => setTemplateDialog({ ...templateDialog, template: { ...templateDialog.template, channel: value } })}
              >
                <SelectTrigger>
                  <SelectValue placeholder="Select channel" />
                </SelectTrigger>
                <SelectContent>
                  <SelectItem value="EMAIL">Email</SelectItem>
                  <SelectItem value="SMS">SMS</SelectItem>
                  <SelectItem value="PUSH">Push Notification</SelectItem>
                </SelectContent>
              </Select>
            </div>
            <div>
              <Label>Subject (for email)</Label>
              <Input
                value={templateDialog.template.subject || ''}
                onChange={(e) => setTemplateDialog({ ...templateDialog, template: { ...templateDialog.template, subject: e.target.value } })}
              />
            </div>
            <div>
              <Label>Body</Label>
              <Textarea
                rows={8}
                value={templateDialog.template.body || ''}
                onChange={(e) => setTemplateDialog({ ...templateDialog, template: { ...templateDialog.template, body: e.target.value } })}
                placeholder="Use {{variable}} for dynamic content"
              />
            </div>
            <div className="flex items-center gap-2">
              <Switch
                checked={templateDialog.template.isActive !== false}
                onCheckedChange={(checked) =>
                  setTemplateDialog({
                    ...templateDialog,
                    template: { ...templateDialog.template, isActive: checked },
                  })
                }
              />
              <Label>Active</Label>
            </div>
          </div>
          <DialogFooter>
            <Button variant="outline" onClick={() => setTemplateDialog({ isOpen: false, template: {} })}>
              Cancel
            </Button>
            <Button onClick={handleSaveTemplate}>Save Template</Button>
          </DialogFooter>
        </DialogContent>
      </Dialog>
    </div>
  );
}