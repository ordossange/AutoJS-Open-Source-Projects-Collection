import { useState, useEffect } from 'react';
import { api } from '../lib/api';
import { io } from 'socket.io-client';
import WebApp from '@twa-dev/sdk';

const BACKEND_URL = import.meta.env.VITE_BACKEND_URL || 'http://localhost:3001';

export default function AdminView() {
  const [queue, setQueue] = useState<any[]>([]);
  const [stats, setStats] = useState({ total: 0, waiting: 0, avgTime: 30 });

  const fetchQueue = () => {
    // API returns queue for service 1 (mocked)
    api.get('/api/admin/queue/1', { headers: { 'x-internal-api-key': 'super_secret_internal_key_for_bot' } })
      .then(res => {
        setQueue(res.data);
        setStats({
          total: res.data.length,
          waiting: res.data.filter((q: any) => q.status === 'WAITING').length,
          avgTime: 30
        });
      }).catch(err => {
        console.error(err);
        WebApp.showAlert('Admin ruxsati yo\'q yoki xatolik.');
      });
  };

  useEffect(() => {
    fetchQueue();

    const socket = io(BACKEND_URL);
    socket.on('queue_updated', () => {
      fetchQueue();
    });

    return () => { socket.disconnect(); };
  }, []);

  const updateStatus = async (id: number, status: string) => {
    try {
      await api.post(`/api/admin/queue/${id}/status`, { status }, { headers: { 'x-internal-api-key': 'super_secret_internal_key_for_bot' } });
      fetchQueue();
    } catch (e) {
      console.error(e);
    }
  };

  return (
    <div className="p-4 bg-gray-50 min-h-screen text-gray-900 font-sans">
      <h1 className="text-2xl font-bold mb-6">Admin Panel</h1>
      
      <div className="grid grid-cols-3 gap-3 mb-8">
        <div className="bg-white p-4 rounded-xl shadow-sm border border-gray-100">
          <p className="text-xs text-gray-500 font-semibold uppercase">Jami</p>
          <p className="text-2xl font-black mt-1">{stats.total}</p>
        </div>
        <div className="bg-white p-4 rounded-xl shadow-sm border border-gray-100">
          <p className="text-xs text-gray-500 font-semibold uppercase">Kutmoqda</p>
          <p className="text-2xl font-black mt-1 text-orange-500">{stats.waiting}</p>
        </div>
        <div className="bg-white p-4 rounded-xl shadow-sm border border-gray-100">
          <p className="text-xs text-gray-500 font-semibold uppercase">Vaqt</p>
          <p className="text-2xl font-black mt-1 text-blue-500">~{stats.avgTime}m</p>
        </div>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-gray-100 overflow-hidden">
        <div className="p-4 border-b border-gray-100 flex justify-between items-center bg-gray-50/50">
          <h2 className="font-bold">Navbat ro'yxati</h2>
          <button className="text-sm bg-blue-600 text-white px-3 py-1.5 rounded-lg font-medium">+ Qo'shish</button>
        </div>
        <div className="divide-y divide-gray-100">
          {queue.map(q => (
            <div key={q.id} className="p-4 flex flex-col gap-3">
              <div className="flex justify-between items-start">
                <div>
                  <div className="flex items-center gap-2">
                    <span className="font-black text-lg">#{q.queueNumber}</span>
                    <span className="font-bold">{q.client.vehicles?.[0]?.licensePlate || 'NOMA\'LUM'}</span>
                  </div>
                  <p className="text-sm text-gray-500">{q.client.name} • {q.serviceType.name}</p>
                </div>
                <span className={`px-2 py-1 text-xs font-bold rounded ${q.status === 'WAITING' ? 'bg-orange-100 text-orange-700' : 'bg-blue-100 text-blue-700'}`}>
                  {q.status}
                </span>
              </div>
              <div className="flex gap-2">
                {q.status === 'WAITING' && (
                  <button onClick={() => updateStatus(q.id, 'IN_PROGRESS')} className="flex-1 bg-blue-50 text-blue-600 font-semibold py-2 rounded-lg text-sm">Boshlash</button>
                )}
                {q.status === 'IN_PROGRESS' && (
                  <button onClick={() => updateStatus(q.id, 'COMPLETED')} className="flex-1 bg-green-50 text-green-600 font-semibold py-2 rounded-lg text-sm">Tugatish</button>
                )}
                <button onClick={() => updateStatus(q.id, 'CANCELLED')} className="flex-1 bg-red-50 text-red-600 font-semibold py-2 rounded-lg text-sm">Bekor qilish</button>
              </div>
            </div>
          ))}
          {queue.length === 0 && (
             <div className="p-8 text-center text-gray-500">Hozircha navbat bo'sh</div>
          )}
        </div>
      </div>
    </div>
  );
}
