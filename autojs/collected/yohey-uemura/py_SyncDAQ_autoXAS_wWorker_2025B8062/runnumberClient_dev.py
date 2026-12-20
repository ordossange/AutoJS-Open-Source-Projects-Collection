import sys, os, string, io, glob, re, yaml, math, time, shutil, queue
from itertools import count
import numpy as np
import pandas as pd
import subprocess as sub
from silx.gui.qt import QObject, QThread, QTimer, pyqtSignal as Signal, pyqtSlot as Slot
from joblib import Parallel, delayed

try:
    import dbpy
    import stpy
except:
    print ('Failed to load dbpy/stpy')
    sys.exit()

class Worker(QThread):
    data_queued = Signal()
    echo_rnum = Signal(int)
    

    def __init__(self, BL, stop_after=0, parent=None):
        super().__init__(parent)
        self.BL = BL
        self.stop_after = stop_after
        self.process = 1

    def run(self):
        while self.process:
            _runnumber = dbpy.read_runnumber_newest(self.BL)
            self.echo_rnum.emit(_runnumber)
            time.sleep(5)

class syncDAQ(QThread):
    process_end = Signal(float)

    def __init__(self, BL, rnum, confdir, outpath, devlist, parent=None):
        super().__init__(parent)
        self.BL = BL
        self.rnum = rnum
        self.confdir = confdir
        self.outpath = outpath
        self.devlist = devlist

    def run(self):
        try:
            stime = time.time()
            taglist_all = []
            filterlist = self.confdir + '/' + 'FEL_openshutter_beamon.txt'
            args = ['MakeTagList', '-r', str(self.rnum), '-b', str(self.BL), '-inp', filterlist]
            P_MkTagList = sub.Popen(args, stdout=sub.PIPE)
            stdout, stderror = P_MkTagList.communicate()
            for term in io.StringIO(stdout.decode('utf-8')):
                if re.match(r'^\d+$', term.rstrip()):
                    taglist_all.append(int(term.rstrip()))
            
            taglist_laseron = []
            filterlist = self.confdir + '/' + 'FEL_LH1_openshutter_beamon.txt'
            args = ['MakeTagList', '-r', str(self.rnum), '-b', str(self.BL), '-inp', filterlist]
            P_MkTagList = sub.Popen(args, stdout=sub.PIPE)
            stdout, stderror = P_MkTagList.communicate()
            for term in io.StringIO(stdout.decode('utf-8')):
                if re.match(r'^\d+$', term.rstrip()):
                    taglist_laseron.append(int(term.rstrip()))

            taglist_laseron = np.array(taglist_laseron)
            taglist_laseroff = np.array([x for x in taglist_all if not x in taglist_laseron])

            taghi = dbpy.read_hightagnumber(self.BL, self.rnum)

            motors = [d for d in self.devlist if 'xfel_bl_3_st_2_motor' in d]
            pds = [d for d in self.devlist if 'xfel_bl_3_st_2_pd_user' in d]

            out = Parallel(n_jobs=8, backend='threading')(
                delayed(dbpy.read_syncdatalist)(d, taghi, tuple(taglist_all)) for d in self.devlist)
            df = {}
            df['#Tag'] = np.array([str(tag) for tag in taglist_all])
            df['mono'] = np.array(out[0])
            for k, _motor in enumerate(motors):
                df[_motor.replace('xfel_bl_3_st_2_', '').replace('/position', '')] = np.array(out[1 + k])
            nums_pds = ['pd_' + term.replace('xfel_bl_3_st_2_pd_user_', '').replace('_fitting_peak/voltage', '') for
                        term in self.devlist[len(motors) + 1:-1]]
            for i, label in enumerate(nums_pds):
                df[label] = np.array(out[len(motors) + 1 + i])
            df['laser_pd'] = np.array(out[-1])
            pd.DataFrame(df).to_csv(self.outpath + '/' + f"r{self.rnum}" + '/' + f'laserall_r{self.rnum}.csv',index=False)

            subsets = {key: df[key] for key in df.keys() if key != '#Tag'}

            datasets = pd.DataFrame(subsets,index=np.array(taglist_all))
            print (datasets.index)

            if taglist_laseron.size and taglist_laseroff.size:
                print (">>> Here <<<")
                for z, _taglist in enumerate([taglist_laseron, taglist_laseroff]):
                    ONOFF = 'laseron' * (z == 0) + 'laseroff' * (z == 1)
                    selected = datasets.loc[_taglist[:]]
                    pd.DataFrame(selected).to_csv(self.outpath + '/' + f"r{self.rnum}" + '/' + f'{ONOFF}_r{self.rnum}.csv',index_label='#Tag')
            else:
                print (len(taglist_laseron), len(taglist_laseroff))

        except Exception as e:
            exc_type, exc_obj, exc_tb = sys.exc_info()
            linenumber = exc_tb.tb_lineno
            print(f'Line {linenumber}: {str(e)}')
        self.process_end.emit(time.time() - stime)

class QBridgeClient(QObject):
    worker = None
    syncdaq = None
    _dequeuing = False
    stopped = Signal()
    new_runnumber = Signal(int,str)
    _msg = Signal(str)

    new_data = Signal(list,list,list)
    HOMEDIR = os.environ['HOME']
    PYDIR = HOMEDIR+'/python'
    PROGRAMDIR = PYDIR+'/py_SyncDAQ_autoXAS_wWorker_2025B8062'
    confdir = PROGRAMDIR+'/Event_Conf'


    def __init__(self, BL, rstart, r_end, devlist = [], outpath = None, parent=None):
        super().__init__(parent)
        self.BL = BL
        self.rstart = self.runnumber = rstart
        self.r_end = r_end
        self.devlist = devlist
        self.new_data = Signal(list, list, list)
        self.outpath = outpath


    def set_endpoint(self, rstart, r_end, devlist,outpath):
        self.rstart = self.runnumber = rstart
        self.r_end = r_end
        self.devlist = devlist
        self.outpath = outpath

    def start(self, stop_after=0):
        print ("Start Client")
        print (self.outpath)
        """Start receiving data

        Connect to the ``new_data`` signal to handle incoming data.

        If stop_after > 0, it will automatically stop once N trains have been
        received. Otherwise, it continues until ``.stop()`` is called.
        """
        if self.worker is not None:
            raise RuntimeError("Client is already running")
        self.worker = worker = Worker(
            self.BL,stop_after=stop_after, parent=self,
        )
        worker.echo_rnum.connect(self._dequeue_one)
        worker.finished.connect(self._worker_finished)
        worker.start()

    @property
    def is_active(self):
        if self.worker is not None:
            print ("Worker is running")
            return 1
        else:
            return 0

    def set_new_runnumber(self,t_process):
        self.runnumber += 1
        self.new_runnumber.emit(self.runnumber,f"     ########## process ends: {t_process:.1f} s ###########")
        # self._msg.emit(f"     ########## process ends: {t_process:.1f} s ###########")

    def reset_worker(self):
        self.syncdaq = None

    def _dequeue_one(self,rnum):
        print (rnum)
        if rnum > self.runnumber and self.runnumber <= self.r_end:
            if self.syncdaq is None:
                self._msg.emit('ready to convert run' + str(self.runnumber) + '...')
                print (f">>>>> Make Taglist run:{self.runnumber}<<<<<")
                self._msg.emit(f"     >>>>> Make Taglist run:{self.runnumber}<<<<<")
                try:
                    if not os.path.isdir(self.outpath + '/' + f"r{self.runnumber}"):
                        os.mkdir(self.outpath + '/' + f'r{self.runnumber}')

                    self.syncdaq = syncDAQ(self.BL, self.runnumber, self.confdir, self.outpath, self.devlist,parent=self)
                    self.syncdaq.process_end.connect(self.set_new_runnumber)
                    self.syncdaq.finished.connect(self.reset_worker)
                    self._msg.emit(f"     >>>>> take data from the server <<<<<")
                    self.syncdaq.start()
                    #print (taglist_all)
                    #self.new_data.emit(taglist_all,taglist_laseron,taglist_laseroff)
                except Exception as e:
                    print (e)
                    return
        elif rnum >= self.runnumber and self.runnumber <= self.r_end:
            print (f" >>>>> The runnumber={self.runnumber} is not ready <<<<<")
        else:
            print (f" >>>>> The runnumber={self.runnumber} exceeds the maximum<<<<<")
            self.new_runnumber.emit(self.runnumber, '')
            self.stop()

            

    # Sending received data as signals from the thread causes issues if they
    # are emitted faster than they are processed. This mechanism uses a bounded
    # queue to limit how much data is buffered, and uses QTimer to pull data
    # out of the queue and turn it into signals in cooperation with the event
    # loop. User code should be able to connect to the new_data signal without
    # knowing about this.
    # @Slot()
    # def _start_dequeueing(self):
    #     if not self._dequeuing:
    #         self._dequeuing = True
    #        QTimer.singleShot(0, self._dequeue_one)

    def stop(self):
        """Stop receiving data"""
        if self.worker is None:
            return
        else:
            self.worker.process = 0

    def _worker_finished(self):
        self.worker.deleteLater()
        self.worker = None
        self.stopped.emit()
