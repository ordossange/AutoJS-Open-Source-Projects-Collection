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
            

class QBridgeClient(QObject):
    worker = None
    _dequeuing = False
    stopped = Signal()
    new_runnumber = Signal(int)

    new_data = Signal(list,list,list)
    HOMEDIR = os.environ['HOME']
    PYDIR = HOMEDIR+'/python'
    PROGRAMDIR = PYDIR+'/py_SyncDAQ_autoXAS_wWorker'
    confdir = PROGRAMDIR+'/Event_Conf'


    def __init__(self, BL, rstart, r_end, devlist = [], outpath=PROGRAMDIR, parent=None):
        super().__init__(parent)
        self.BL = BL
        self.rstart = self.runnumber = rstart
        self.r_end = r_end
        self.devlist = devlist
        self.new_data = Signal(list, list, list)


    def set_endpoint(self, rstart, r_end, devlist,outpath):
        self.rstart = self.runnumber = rstart
        self.r_end = r_end
        self.devlist = devlist
        self.outpath = outpath

    def start(self, stop_after=0):
        print ("Start Client")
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

    def _dequeue_one(self,rnum):
        if rnum > self.runnumber and self.runnumber <= self.r_end:
            print (f" >>>>> Make Taglist run:{self.runnumber}<<<<<")
            try:
                if not os.path.isdir(self.outpath + '/' + f"r{self.runnumber}"):
                    os.mkdir(self.outpath + '/' + f'r{self.runnumber}')

                taglist_all = []
                filterlist = self.confdir + '/' + 'FEL_openshutter_beamon.txt'
                args = ['MakeTagList', '-r', str(self.runnumber), '-b', str(self.BL), '-inp', filterlist]
                P_MkTagList = sub.Popen(args, stdout=sub.PIPE)
                stdout, stderror = P_MkTagList.communicate()
                for term in io.StringIO(stdout.decode('utf-8')):
                    if re.match(r'^\d+$', term.rstrip()):
                        taglist_all.append(int(term.rstrip()))

                taglist_laseron = []
                filterlist = self.confdir + '/' + 'FEL_LH1_openshutter_beamon.txt'
                args = ['MakeTagList', '-r', str(self.runnumber), '-b', str(self.BL), '-inp', filterlist]
                P_MkTagList = sub.Popen(args, stdout=sub.PIPE)
                stdout, stderror = P_MkTagList.communicate()
                for term in io.StringIO(stdout.decode('utf-8')):
                    if re.match(r'^\d+$', term.rstrip()):
                        taglist_laseron.append(int(term.rstrip()))

                taglist_laseroff = [x for x in taglist_all if not x in taglist_laseron]
                
                taghi = dbpy.read_hightagnumber(self.BL, self.runnumber)
                print (self.devlist)
                if taglist_laseron and taglist_laseroff:
                    for z, _taglist in enumerate([taglist_laseron, taglist_laseroff]):
                        out = Parallel(n_jobs = 5, backend='threading')(delayed(dbpy.read_syncdatalist)(d, taghi, tuple(_taglist)) for d in self.devlist)
                        print (len(out))
                        df = {}
                        df['#Tag'] = np.array([str(tag) for tag in _taglist])
                        df['mono'] = np.array(out[0])
                        df['motor_1'] = np.array(out[1])
                        nums_pds = ['pd_'+term.replace('xfel_bl_3_st_2_pd_user_','').replace('_fitting_peak/voltage','') for term in self.devlist[2:]]
                        for i, label in enumerate(nums_pds):
                            df[label] = np.array(out[2+i])
                        ONOFF = 'laseron'*(z == 0) + 'laseroff'*(z == 1)
                        pd.DataFrame(df).to_csv(self.outpath + '/' + f"r{self.runnumber}"+'/'+f'{ONOFF}_r{self.runnumber}.csv',index=False)
                else:
                    out = Parallel(n_jobs = 5, backend='threading')(delayed(dbpy.read_syncdatalist)(d, taghi, tuple(taglist_all)) for d in self.devlist)
                    df = {}
                    df['#Tag'] = np.array([str(tag) for tag in taglist_all])
                    df['mono'] = np.array(out[0])
                    df['motor_1'] = np.array(out[1])
                    nums_pds = ['pd_'+term.replace('xfel_bl_3_st_2_pd_user_','').replace('_fitting_peak/voltage','') for term in self.devlist[2:]]
                    for i, label in enumerate(nums_pds):
                        df[label] = np.array(out[2+i])
                    pd.DataFrame(df).to_csv(self.outpath + '/' + f"r{self.runnumber}"+'/'+f'laserall_r{self.runnumber}.csv',index=False)

                self.runnumber += 1
                self.new_runnumber.emit(self.runnumber)
                #print (taglist_all)
                #self.new_data.emit(taglist_all,taglist_laseron,taglist_laseroff)
            except Exception as e:
                print (e)
                self.runnumber += 1
                self.new_runnumber.emit(self.runnumber)
                return
        else:
            print (f" >>>>> The runnumber={self.runnumber} exceeds the maximum<<<<<")
            self.new_runnumber.emit(self.runnumber)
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
