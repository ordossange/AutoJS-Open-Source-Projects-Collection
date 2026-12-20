import AreaManager from '@/components/area/AreaManager';
import BackupPanel from '@/components/settings/BackupPanel';

export default function SettingsPage() {
  return (
    <div className="px-4 py-5 sm:px-6">
      <header className="border-b border-border pb-4">
        <h1 className="text-xl font-bold">设置</h1>
      </header>
      <div className="space-y-6 py-5">
        <AreaManager />
        <BackupPanel />
      </div>
    </div>
  );
}
