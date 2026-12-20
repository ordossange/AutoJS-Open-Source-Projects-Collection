import { useState, useEffect } from 'react';
import WebApp from '@twa-dev/sdk';
import { api } from '../lib/api';
import { io } from 'socket.io-client';
import { Car, Clock, Settings, CheckCircle } from 'lucide-react';

const BACKEND_URL = import.meta.env.VITE_BACKEND_URL || 'http://localhost:3001';

export default function ClientView() {
  const [step, setStep] = useState(0); // 0: Select Branch, 1: Select Service, 2: Form, 3: Status
  const [branches, setBranches] = useState<any[]>([]);
  const [selectedBranch, setSelectedBranch] = useState<any>(null);
  const [serviceTypes, setServiceTypes] = useState<any[]>([]);
  const [selectedService, setSelectedService] = useState<any>(null);
  const [formData, setFormData] = useState({ brand: '', model: '', licensePlate: '', phone: '' });
  const [queueStatus, setQueueStatus] = useState<any>(null);

  useEffect(() => {
    // 1. Fetch Branches and Service Types
    api.get('/api/services').then(res => {
      setBranches(res.data);
      if (res.data.length === 1) {
        setSelectedBranch(res.data[0]);
        setStep(1);
      }
    }).catch(console.error);
    api.get('/api/service-types').then(res => setServiceTypes(res.data)).catch(console.error);

    // 2. Check if user already in queue
    if (WebApp.initDataUnsafe?.user?.id) {
      api.get(`/api/client/${WebApp.initDataUnsafe.user.id}`)
        .then(res => {
          const client = res.data;
          if (client?.queues?.length > 0 && client.queues[0].status === 'WAITING') {
            setQueueStatus(client.queues[0]);
            setStep(3);
          }
        })
        .catch(console.error);
    }

    // 3. Setup WebSocket listener
    const socket = io(BACKEND_URL);
    socket.on('queue_updated', () => {
      // Re-fetch client queue status if there's an update in the service
      if (WebApp.initDataUnsafe?.user?.id && step === 3) {
        api.get(`/api/client/${WebApp.initDataUnsafe.user.id}`)
          .then(res => {
            const client = res.data;
            if (client?.queues?.length > 0 && client.queues[0].status === 'WAITING') {
              setQueueStatus(client.queues[0]);
            } else if (client?.queues?.length > 0 && client.queues[0].status === 'COMPLETED') {
              setQueueStatus({ ...client.queues[0], finished: true });
            }
          });
      }
    });

    return () => { socket.disconnect(); };
  }, [step]);

  const handleJoinQueue = async () => {
    try {
      const payload = {
        telegramId: String(WebApp.initDataUnsafe?.user?.id || 'demo'),
        name: WebApp.initDataUnsafe?.user?.first_name || 'Demo User',
        serviceId: selectedBranch.id,
        serviceTypeId: selectedService.id,
        vehicleData: formData
      };
      const res = await api.post('/api/queue/join', payload);
      setQueueStatus(res.data);
      setStep(3);
    } catch (e: any) {
      console.error(e);
      WebApp.showAlert(e.response?.data?.message || 'Xatolik yuz berdi!');
    }
  };

  const getWaitingCount = () => {
    if (!queueStatus) return 0;
    return Math.max(0, queueStatus.queueNumber - 1);
  };

  if (step === 0) {
    return (
      <div className="p-4 space-y-4">
        <h1 className="text-2xl font-bold mb-4">Filialni tanlang</h1>
        <div className="grid gap-3">
          {branches.map(b => (
            <button
              key={b.id}
              onClick={() => { setSelectedBranch(b); setStep(1); }}
              className="flex items-center justify-between p-4 bg-tg-secondaryBg rounded-xl shadow-sm active:scale-95 transition-transform"
            >
              <span className="font-medium text-lg">{b.name}</span>
            </button>
          ))}
          {branches.length === 0 && <p className="text-tg-hint text-center py-8">Filiallar mavjud emas</p>}
        </div>
      </div>
    );
  }

  if (step === 1) {
    return (
      <div className="p-4 space-y-4">
        <h1 className="text-2xl font-bold mb-4">Xizmat turini tanlang</h1>
        <div className="grid gap-3">
          {serviceTypes.map(s => (
            <button
              key={s.id}
              onClick={() => { setSelectedService(s); setStep(2); }}
              className="flex items-center justify-between p-4 bg-tg-secondaryBg rounded-xl shadow-sm active:scale-95 transition-transform"
            >
              <div className="flex items-center gap-3">
                <Settings className="text-tg-primary" />
                <span className="font-medium text-lg">{s.name}</span>
              </div>
              <span className="text-tg-hint text-sm">{s.durationMin} daq</span>
            </button>
          ))}
          {serviceTypes.length === 0 && (
             <button onClick={() => { setSelectedService({id: 1, name: 'Moy almashtirish', durationMin: 30}); setStep(2); }} className="flex items-center justify-between p-4 bg-tg-secondaryBg rounded-xl shadow-sm active:scale-95 transition-transform">
               <div className="flex items-center gap-3"><Settings className="text-tg-primary" /><span className="font-medium text-lg">Moy almashtirish</span></div>
             </button>
          )}
        </div>
      </div>
    );
  }

  if (step === 2) {
    return (
      <div className="p-4 space-y-6">
        <div>
          <h1 className="text-2xl font-bold">Ma'lumotlarni kiriting</h1>
          <p className="text-tg-hint text-sm mt-1">{selectedService?.name}</p>
        </div>

        <div className="space-y-4">
          <div>
            <label className="block text-sm font-medium mb-1">Avto markasi</label>
            <input type="text" placeholder="Masalan: Chevrolet" className="w-full p-3 rounded-lg bg-tg-secondaryBg outline-none" value={formData.brand} onChange={e => setFormData({...formData, brand: e.target.value})} />
          </div>
          <div>
            <label className="block text-sm font-medium mb-1">Davlat raqami</label>
            <input type="text" placeholder="Masalan: 01A123AA" className="w-full p-3 rounded-lg bg-tg-secondaryBg outline-none uppercase" value={formData.licensePlate} onChange={e => setFormData({...formData, licensePlate: e.target.value})} />
          </div>
        </div>

        <button 
          onClick={handleJoinQueue}
          disabled={!formData.brand || !formData.licensePlate}
          className="w-full p-4 bg-tg-primary text-tg-primaryText rounded-xl font-semibold disabled:opacity-50"
        >
          Navbatga yozilish
        </button>
        <button onClick={() => setStep(1)} className="w-full p-4 text-tg-primary font-medium">Ortga</button>
      </div>
    );
  }

  if (step === 3 && queueStatus) {
    const ahead = getWaitingCount();
    
    if (queueStatus.finished) {
       return (
         <div className="p-4 flex flex-col items-center justify-center min-h-[80vh] text-center space-y-6">
           <CheckCircle className="w-24 h-24 text-green-500 animate-bounce" />
           <h1 className="text-3xl font-bold text-green-500">Navbat keldi!</h1>
           <p className="text-lg">Mashinangizni topshirishingiz mumkin.</p>
           <button onClick={() => setStep(1)} className="mt-8 w-full p-4 bg-tg-secondaryBg rounded-xl font-medium">Boshqa xizmat tanlash</button>
         </div>
       )
    }

    return (
      <div className="p-4 flex flex-col items-center justify-center min-h-[80vh] text-center space-y-8">
        <div>
          <p className="text-tg-hint font-medium uppercase tracking-wider mb-2">Sizning navbatingiz</p>
          <div className="text-7xl font-black text-tg-primary drop-shadow-md">
            #{queueStatus.queueNumber}
          </div>
        </div>

        <div className="w-full max-w-xs bg-tg-secondaryBg rounded-2xl p-6 space-y-6 shadow-sm border border-black/5">
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-2 text-tg-hint">
              <Car size={20} />
              <span>Oldinda:</span>
            </div>
            <span className="text-2xl font-bold">{ahead} ta</span>
          </div>

          <div className="w-full h-[1px] bg-tg-hint/20"></div>

          <div className="flex items-center justify-between">
            <div className="flex items-center gap-2 text-tg-hint">
              <Clock size={20} />
              <span>Kutish:</span>
            </div>
            <span className="text-lg font-semibold">~{ahead * 30} daq</span>
          </div>
        </div>

        {ahead === 1 && (
           <div className="bg-yellow-100 text-yellow-800 p-3 rounded-lg font-medium animate-pulse">
             Tayyor turing! Sizdan oldin 1 ta mashina qoldi.
           </div>
        )}

        <button className="text-red-500 font-medium p-4 active:opacity-70 transition-opacity">Navbatni bekor qilish</button>
      </div>
    );
  }

  return null;
}
