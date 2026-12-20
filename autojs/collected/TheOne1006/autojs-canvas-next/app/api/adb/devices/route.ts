// app/api/adb/devices/route.ts
import { getConnectedDevices } from '@/lib/adb';

export const dynamic = 'force-dynamic';

export async function GET() {
  try {
    const devices = await getConnectedDevices();
    return Response.json({ devices });
  } catch (error) {
    const message = error instanceof Error ? error.message : '获取设备列表失败';
    return Response.json({ error: message }, { status: 500 });
  }
}
