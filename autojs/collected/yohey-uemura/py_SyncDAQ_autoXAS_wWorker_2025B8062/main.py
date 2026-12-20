#!/usr/bin/env /home/uemura/Apps/anaconda3_2021Aprl/bin/python
import sys, os, string, io, glob, re, yaml, math, time, shutil
import numpy as np
import pandas as pd
from QLed import QLed

import matplotlib.pyplot as plt

import silx
from silx.gui import qt
app = qt.QApplication([])

from silx.gui.plot import PlotWindow, Plot1D, Plot2D, PlotWidget,items
import silx.gui.colors as silxcolors
import silx.io as silxIO

def CC2Eng(M):
    theta = M*4/10**6
    return 12.3984/(6.270832*np.sin(theta*np.pi/180.0))*1000

from mw import Ui_MainWindow
from runnumberClient_dev import QBridgeClient

def msg(txt):
    _msg = qt.QMessageBox()
    _msg.setIcon(qt.QMessageBox.Warning)
    _msg.setText(txt)
    _msg.setStandardButtons(qt.QMessageBox.Ok)
    return _msg

def save_as_9809format(path,runnumber,data,scantype):
    with open(path+'/'+f'r{runnumber}_9809.txt','w') as f:
        header = "# 9809     SACLA   BL03 EH2\n"
        header += f"# Run number: {runnumber}\n"
        header += f"# Scan type: {scantype}\n"
        header += f"# BL03EH2     Fluorescence( 3)  Repetition= 1   "
        Npoints = data['scan_axis'].size
        header += f"Points= {Npoints}\n"
        header += "# Param file : xxxxx.p    scan axis(1)     Block =  "
        # f.write(header)
        totaltime = (data['Nshots_on'] + data['Nshots_off'])/30


        """
                Try to find scan parameters
        """
        ptxt = ''
        try:
            params = data['scan_axis']
            blocks, deltas = [1], [0]
            p, j = 0.0, 0
            for i, de in enumerate(np.diff(params)):
                if i == 0:
                    deltas[j] = np.round(de, 2)
                elif deltas[j] != np.round(de, 2):
                    blocks.append(1)
                    j += 1
                    deltas.append(np.round(de, 2))
                else:
                    blocks[j] += 1
            for i, t in enumerate(['# Block', 'Init', 'Final', 'Step', 'Nshots', 'Num']):
                if i == 0:
                    ptxt += '{:>7}'.format(t)
                else:
                    ptxt += '{:>10}'.format(t)
            ptxt += '\n'

            blocks = np.array(blocks)
            header+=f'{blocks.size:>3d}'
            offset = 0
            for i in range(blocks.size):
                ptxt += f'#{i+1:>6d}'
                if i == 0:
                    ptxt += f'{params[0]:>10.3f}' + f'{params[blocks[i]]:>10.3f}' + f'{deltas[i]:>10.3f}'
                else:
                    ptxt += f'{params[offset]:>10.3f}' + f'{params[offset + blocks[i]]:>10.3f}' + f'{deltas[i]:>10.3f}'

                Nshots = data['Nshots_on'][offset + 1] + data['Nshots_off'][offset + 1]
                ptxt += f'{Nshots:>10.3f}'
                ptxt += f'{blocks[i]:>10.3f}' + '\n' if i < blocks.size - 1 else f'{blocks[i] + 1:>10.3f}' + '\n'
                offset += blocks[i]

            # f.write(ptxt+'\n')
        except Exception as e:
            exc_type, exc_obj, exc_tb = sys.exc_info()
            linenumber = exc_tb.tb_lineno
            print(f'<save_as_9809format>: Line {linenumber}\n {str(e)}')
            ptxt = ''
        f.write(header+'\n\n'+ptxt+'\n')

        header='#'
        if scantype == 'energy' :
            header += f'{"Energy(eV)":>11}'+f'{"delay(ps)":>12}'
        elif scantype == 'delay':
            header += f'{"delay(ps)":>12}' + f'{"Energy(eV)":>12}'
        else:
            header += f'{"motor(pls)":>12}' + f'{"Energy(eV)":>12}'
        header += f'{"time(s)":>8}'
        for h in ['xas_on','xas_off','diff','err_on','err_off', 'err_diff', 'Nshots_on', 'Nshots_off', 'I0_on', 'I0_off', 'If_on', 'If_off']:
            if h in ['I0_on', 'I0_off', 'If_on', 'If_off']:
                header += f'{h:>16}'
            else:
                header += f'{h:>12}'
        header += "\n"
        f.write(header)

        txt = ''

        for i in range(Npoints):
            txt += f"{data['scan_axis'][i]:12.3f}"
            if scantype == 'energy':
                txt += f"{data['delay'][i]:12.2f}"
            else:
                txt += f"{data['energy'][i]:12.3f}"
            txt += f'{totaltime[i]:8.1f}'
            for k, h in enumerate(['xas_on', 'xas_off','diff','err_on','err_off', 'err_diff',
                                   'Nshots_on', 'Nshots_off', 'I0_on', 'I0_off','If_on', 'If_off']):
                if k < 5:
                    txt += f'{data[h][i]:12.8f}'
                elif k >= 6 and k < 8:
                    txt += f'{data[h][i]:12.0f}'
                else:
                    txt += f'{data[h][i]:16.8f}'
            txt +='\n'
        f.write(txt)
        f.close()
        
        


class MainWindow(qt.QMainWindow):

    HOMEDIR = os.environ['HOME']
    PYDIR = HOMEDIR+'/python'
    PROGRAMDIR = PYDIR+'/py_SyncDAQ_autoXAS_wWorker_2025B8062'
    confdir = PROGRAMDIR+'/Event_Conf'
    sig = qt.pyqtSignal(bool)
    
    def __init__(self):
        super(MainWindow, self).__init__()
        self.u = Ui_MainWindow()
        self.u.setupUi(self)

        # self.motorlist = yaml.load(open(self.PROGRAMDIR+'/motorlist.yaml'),Loader=yaml.Loader)['eqid']
        self.set_motors()
        self.set_pds()

        ############ Plotters ############
        self.plot_xas = Plot1D()
        self.plot_intensity = Plot1D()
        
        self.fig, self.ax = plt.subplots(1,2,figsize=(8,4))
        self.ax2 = self.ax[0].twinx()
        self.ax3 = self.ax[1].twinx()
        
        layout = qt.QVBoxLayout()
        self.u.widget.setLayout(layout)
        layout.addWidget(self.plot_xas)
        
        layout = qt.QVBoxLayout()
        self.u.widget_2.setLayout(layout)
        layout.addWidget(self.plot_intensity)

        # pixmapi = getattr(qt.QStyle, 'SP_BrowserReload')
        # icon = self.style().standardIcon(pixmapi)
        # self.u.pushButton.setIcon(icon)

        ### LEDs
        self.led_pp = QLed(self, onColour=QLed.Red, shape=QLed.Circle)
        self.led_static = QLed(self, onColour=QLed.Green, shape=QLed.Circle)

        layout = qt.QHBoxLayout()
        self.u.wd_led1.setLayout(layout)
        layout.addWidget(self.led_pp)

        layout2 = qt.QHBoxLayout()
        self.u.wd_led2.setLayout(layout2)
        layout2.addWidget(self.led_static)

        def chooseDatDir():
            _dir = self.u.textBrowser.toPlainText()
            self.u.textBrowser.clear()
            basedir = self.HOMEDIR
            if os.path.isdir(_dir):
                basedir = _dir

            datdir = qt.QFileDialog.getExistingDirectory(None, 'Select a folder:',
                                                            basedir, qt.QFileDialog.ShowDirsOnly)
            self.u.textBrowser.append(datdir.rstrip())

        self.u.pB_path.clicked.connect(chooseDatDir)
        self.u.sB_RN_start.valueChanged[int].connect(self.u.sB_RN_end.setMinimum)
        self.u.sB_RN_start.valueChanged[int].connect(self.u.progressBar.setMinimum)
        self.u.sB_RN_start.valueChanged[int].connect(self.u.progressBar.setValue)
        self.u.sB_RN_end.valueChanged[int].connect(self.u.progressBar.setMaximum)
        
        self.show()
        run_start, run_end = self.u.sB_RN_start.value(), self.u.sB_RN_end.value()
        self.current_rnum = self.u.sB_RN_start.value()
        device_list = ['xfel_bl_3_st_1_motor_3/position']
        device_list += [ self.motorlist[self.u.listWidget.item(n).text()] +'/position' for n in range(self.u.listWidget.count()) if self.u.listWidget.item(n).isSelected()]
        device_list += [f'xfel_bl_3_st_2_pd_user_{j}_fitting_peak/voltage' for j in range(1,16) if getattr(self.u,f"pdI0_{j}").isChecked()]+\
                       [f'xfel_bl_3_st_2_pd_user_{j}_fitting_peak/voltage' for j in range(1, 16) if getattr(self.u, f"pdI_{j}").isChecked()]
        device_list += [self.laser_pd]
        self.num_pdlist = [ j for j in range(1,16) if getattr(self.u,f"pdI0_{j}").isChecked()]+ \
                                  [j for j in range(1, 16) if getattr(self.u, f"pdI_{j}").isChecked()]
        self.client = QBridgeClient(3, run_start,run_end,device_list,self.PROGRAMDIR,parent=self)
        self.u.pB_run.clicked.connect(self.start_stop_client)
        self.client.stopped.connect(self.toggle_button)
        self.client.new_runnumber.connect(self.update_runnumber)
        self.client._msg.connect(self.u.textBrowser_2.append)
        self.u.pushButton.clicked.connect(self.set_motors)
        self.u.pushButton_2.clicked.connect(self.set_pds)

    # def takeScreenshot(self,outpath):
    #     screen = app.primaryScreen()
    #     screenshot = screen.grabWindow(0)
    #     screenshot.save(f'{outpath}/screenshot.jpg', 'jpg')

    def set_motors(self):
        self.motorlist = yaml.load(open(self.PROGRAMDIR + '/expconf.yaml'), Loader=yaml.Loader)['eqid']
        self.laser_pd = yaml.load(open(self.PROGRAMDIR + '/expconf.yaml'), Loader=yaml.Loader)['laser']['pd']
        self.u.listWidget.clear()
        self.u.listWidget.addItems(self.motorlist.keys())
        for idx in range(self.u.listWidget.count()):
            self.u.listWidget.item(idx).setSelected(True)

    def set_pds(self):
        try:
            df = yaml.load(open(self.PROGRAMDIR + '/expconf.yaml'), Loader=yaml.Loader)['pds']
            I0_pds = df['I0']
            If_pds = df['If']
            for j in range(1,16):
                getattr(self.u,f"pdI0_{j}").setChecked(False)
                getattr(self.u,f"pdI_{j}").setChecked(False)
            for j in I0_pds:
                getattr(self.u,f"pdI0_{j}").setChecked(True)
            for j in If_pds:
                getattr(self.u,f"pdI_{j}").setChecked(True)

        except Exception as e:
            exc_type, exc_obj, exc_tb = sys.exc_info()
            linenumber = exc_tb.tb_lineno
            print(f'set_pds: Line {linenumber}\n {str(e)}')
            ptxt = ''
        


    def toggle_button(self):
        if self.u.pB_run.isChecked():
            self.u.pB_run.toggle()

    def update_runnumber(self,value,_msg):
        if self.current_rnum < value:
            self.u.textBrowser_2.append(_msg)
            stime = time.time()
            self.u.progressBar.setValue(self.current_rnum)
            self.u.lcdNumber.display(self.current_rnum)
            motors = [self.motorlist[self.u.listWidget.item(n).text()]  for n in range(self.u.listWidget.count()) if self.u.listWidget.item(n).isSelected()]
            motor_labels = [self.u.listWidget.item(n).text()  for n in range(self.u.listWidget.count()) if self.u.listWidget.item(n).isSelected()]

            ###### Post processing #####
            sI0_1, sI0_2, sIf = f'pd_{self.num_pdlist[0]}', f'pd_{self.num_pdlist[1]}', f'pd_{self.num_pdlist[2]}'
            I0_ll, I0_ul, If_ll, If_ul = self.u.dsb_I0_ll.value(), self.u.dsb_I0_ul.value(), self.u.dsb_If_ll.value(), self.u.dsb_If_ul.value()
            label = 'laser_pd'

            self.path_to_data = self.u.textBrowser.toPlainText()+'/'+f'r{self.current_rnum}'
            if os.path.isfile(self.path_to_data+'/'+f'laseron_r{self.current_rnum}.csv') and os.path.isfile(self.path_to_data+'/'+f'laseroff_r{self.current_rnum}.csv'):
                self.led_pp.setValue(True)
                self.led_static.setValue(False)

                self.u.textBrowser_2.append("     >>>>>>>>>> Post processing <<<<<<<<<<")
                self.u.textBrowser_2.append('     ########## Laser Off ##########')
                df = pd.read_csv(self.path_to_data + '/' +  f'laseroff_r{self.current_rnum}.csv')

                _df = {
                    'Tag': [],
                    'mono': [],
                    sI0_1: [],
                    sI0_2: [],
                    sIf: [],
                }
                for _m in motors:
                    _df[_m.replace('xfel_bl_3_st_2_','')] = []
                for i, tag in enumerate(df['#Tag'].values):
                    _df['Tag'].append(tag)
                    _df['mono'].append(int(df['mono'].values[i].replace('pulse', '')))
                    for _m in motors:
                        _df[_m.replace('xfel_bl_3_st_2_', '')].append(int(df[_m.replace('xfel_bl_3_st_2_', '')].values[i].replace('pulse', '')))

                    ######### pd: I0_1 ##########
                    if ('not-converged' in df[sI0_1].values[i]) or ('saturated' in df[sI0_1].values[i]):
                        _df[sI0_1].append(np.nan)
                    else:
                        _df[sI0_1].append(float(df[sI0_1].values[i].replace('V', '')))

                    ######### pd: I0_2 ##########
                    if ('not-converged' in df[sI0_2].values[i]) or ('saturated' in df[sI0_2].values[i]):
                        _df[sI0_2].append(np.nan)
                    else:
                        _df[sI0_2].append(float(df[sI0_2].values[i].replace('V', '')))

                    ######### pd: If ##########
                    if ('not-converged' in df[sIf].values[i]) or ('saturated' in df[sIf].values[i]):
                        _df[sIf].append(np.nan)
                    else:
                        _df[sIf].append(float(df[sIf].values[i].replace('V', '')))

                    ######### pd: laser ########
                    _df[label] = []
                    if ('not-converged' in df[label].values[i]) or ('saturated' in df[label].values[i]):
                        _df[label].append(np.nan)
                    else:
                        _df[label].append(float(df[label].values[i].replace('V', '')))

                dfout = {
                        'mono': np.array(_df['mono']),
                        'I0': (np.array(_df[sI0_1]) + np.array(_df[sI0_2]))/2,
                        'If': np.array(_df[sIf])
                    }
                dfout[label] = _df[label]

                for _m in motors:
                    dfout[_m.replace('xfel_bl_3_st_2_','')] = np.array(_df[_m.replace('xfel_bl_3_st_2_','')])

                data_off = pd.DataFrame(
                    dfout,
                    index=_df['Tag']
                )
                data_off.to_hdf(self.path_to_data + '/' + f'laseroff_r{self.current_rnum}.ph5',key = 'data')

                self.u.textBrowser_2.append('     ########## Laser On ##########')
                df = pd.read_csv(self.path_to_data + '/' + f'laseron_r{self.current_rnum}.csv')

                _df = {
                    'Tag': [],
                    'mono': [],
                    sI0_1: [],
                    sI0_2: [],
                    sIf: [],
                }

                for _m in motors:
                    _df[_m.replace('xfel_bl_3_st_2_', '')] = []

                for i, tag in enumerate(df['#Tag'].values):
                    _df['Tag'].append(tag)
                    _df['mono'].append(int(df['mono'].values[i].replace('pulse', '')))
                    for _m in motors:
                        _df[_m.replace('xfel_bl_3_st_2_', '')].append(
                            int(df[_m.replace('xfel_bl_3_st_2_', '')].values[i].replace('pulse', '')))

                    ######### pd: I0_1 ##########
                    if ('not-converged' in df[sI0_1].values[i]) or ('saturated' in df[sI0_1].values[i]):
                        _df[sI0_1].append(np.nan)
                    else:
                        _df[sI0_1].append(float(df[sI0_1].values[i].replace('V', '')))

                    ######### pd: I0_2 ##########
                    if ('not-converged' in df[sI0_2].values[i]) or ('saturated' in df[sI0_2].values[i]):
                        _df[sI0_2].append(np.nan)
                    else:
                        _df[sI0_2].append(float(df[sI0_2].values[i].replace('V', '')))

                    ######### pd: If ##########
                    if ('not-converged' in df[sIf].values[i]) or ('saturated' in df[sIf].values[i]):
                        _df[sIf].append(np.nan)
                    else:
                        _df[sIf].append(float(df[sIf].values[i].replace('V', '')))

                    ######### pd: laser ########
                    _df[label] = []
                    if ('not-converged' in df[label].values[i]) or ('saturated' in df[label].values[i]):
                        _df[label].append(np.nan)
                    else:
                        _df[label].append(float(df[label].values[i].replace('V', '')))

                dfout = {
                    'mono': np.array(_df['mono']),
                    'I0': (np.array(_df[sI0_1]) + np.array(_df[sI0_2])) / 2,
                    'If': np.array(_df[sIf])
                }
                dfout[label] = _df[label]

                for _m in motors:
                    dfout[_m.replace('xfel_bl_3_st_2_', '')] = np.array(_df[_m.replace('xfel_bl_3_st_2_', '')])

                data_on = pd.DataFrame(
                    dfout,
                    index=_df['Tag']
                )
                data_on.to_hdf(self.path_to_data + '/' + f'laseron_r{self.current_rnum}.ph5',key = 'data')

                monos = np.unique(data_on['mono'].values)
                delaymotor = self.motorlist['delay']
                delays = np.unique(data_on[delaymotor.replace('xfel_bl_3_st_2_', '')].values)
                motor_values = np.array([np.unique(data_on[_m.replace('xfel_bl_3_st_2_', '')].values) for _m in motors])
                len_motor_values = np.array([arr.size for arr in motor_values])

                xas_on, xas_off, err_on, err_off = [], [], [], []
                I0_on, I0_off, If_on, If_off, shots_on, shots_off = [], [], [], [], [], []
                laser_pd_on, laser_pd_off = [], []
                if monos.size > 2:
                    for m in monos:
                        Izero = data_off['I0'].values[data_off['mono'].values == m]
                        Iflo = data_off['If'].values[data_off['mono'].values == m]
                        TF = (~np.isnan(Izero)) * (~np.isnan(Iflo) * (Izero > I0_ll) * (Izero < I0_ul) * (Iflo > If_ll) * (Iflo < If_ul))
                        xas_off.append(Iflo[TF].sum() / Izero[TF].sum())
                        std, N = np.std(Iflo[TF] / Izero[TF]), (TF * 1).sum()
                        err_off.append(std / np.sqrt(N))
                        shots_off.append(N)

                        ######### laser pd ##########
                        sig = data_off[label].values[data_off['mono'].values == m]
                        laser_pd_off.append(np.nanmean(sig[TF]))

                        I0_off.append(Izero[TF].sum())
                        If_off.append(Iflo[TF].sum())

                        Izero = data_on['I0'].values[data_on['mono'].values == m]
                        Iflo = data_on['If'].values[data_on['mono'].values == m]
                        TF = (~np.isnan(Izero)) * (~np.isnan(Iflo) * (Izero > I0_ll) * (Izero < I0_ul) * (Iflo > If_ll) * (Iflo < If_ul))
                        xas_on.append(Iflo[TF].sum() / Izero[TF].sum())
                        std, N = np.std(Iflo[TF] / Izero[TF]), (TF * 1).sum()
                        err_on.append(std / np.sqrt(N))
                        shots_on.append(N)

                        ######### laser pd ##########
                        sig = data_on[label].values[data_on['mono'].values == m]
                        laser_pd_on.append(np.nanmean(sig[TF]))

                        I0_on.append(Izero[TF].sum())
                        If_on.append(Iflo[TF].sum())

                    xas_off = np.array(xas_off)
                    xas_on = np.array(xas_on)
                    err_off = np.array(err_off)
                    err_on = np.array(err_on)

                    I0_on, I0_off, If_on, If_off = np.array(I0_on), np.array(I0_off), np.array(If_on), np.array(If_off)

                    # self.plot_xas.clear()
                    # self.plot_intensity.clear()
                    self.plot_xas.addCurve(CC2Eng(monos), xas_off, linewidth=2, legend='Off')
                    self.plot_xas.addCurve(CC2Eng(monos), xas_on, linewidth=2, legend='On')
                    self.plot_xas.setGraphXLabel('Energy /eV')
                    self.plot_xas.setGraphYLabel('XAS')
                    self.plot_xas.setGraphYLabel('$\Delta$XAS', axis='right')
                    self.plot_xas.addCurve(CC2Eng(monos), xas_on - xas_off, yaxis='right', linewidth=2, legend='diff')

                    self.plot_intensity.addCurve(CC2Eng(monos), I0_off, linewidth=2, legend='I0: off')
                    self.plot_intensity.addCurve(CC2Eng(monos), I0_on, linewidth=2, legend='I0: on')
                    self.plot_intensity.addCurve(CC2Eng(monos), If_off, yaxis='right', linewidth=2, legend='If: off')
                    self.plot_intensity.addCurve(CC2Eng(monos), If_on, yaxis='right', linewidth=2, legend='If: on')
                    self.plot_intensity.setGraphXLabel('Energy /eV')
                    self.plot_intensity.setGraphYLabel('I0')
                    self.plot_intensity.setGraphYLabel('If', axis='right')

                    self.plot_xas.setGraphTitle(f'run{self.current_rnum}')
                    self.plot_intensity.setGraphTitle(f'run{self.current_rnum}')
                    #self.plot_xas.saveGraph(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')
                    
                    """ Save plots uing matplotlib """
                    try:
                        for _ax in [self.ax[0],self.ax[1],self.ax2, self.ax3]:
                            _ax.clear()
                        self.ax[0].set_title('XAS')
                        self.ax[0].set_xlabel('Energy /eV')
                        self.ax[0].set_ylabel('XAS')
                        self.ax2.set_ylabel('$\Delta$XAS')
                        self.ax[0].plot(CC2Eng(monos), xas_off, '-o', markersize=2, label='Off')
                        self.ax[0].plot(CC2Eng(monos), xas_on, '-o', markersize=2, label='On')
                        self.ax2.plot(CC2Eng(monos), xas_on-xas_off, '-o', color='C2', markersize=2, label='dif')
                        self.ax[1].set_title('Intensity')
                        self.ax[1].set_xlabel('Energy /eV')
                        self.ax[1].set_ylabel('I0')
                        self.ax3.set_ylabel('If')
                        self.ax[1].plot(CC2Eng(monos), I0_off, linewidth=2,label='I0: off')
                        self.ax[1].plot(CC2Eng(monos), I0_on, linewidth=2,label='I0: on')
                        self.ax3.plot(CC2Eng(monos), If_off,linewidth=2,color='C7', label='If: off')
                        self.ax3.plot(CC2Eng(monos), If_on,linewidth=2,color='C3', label='If: on')
                        self.fig.tight_layout()
                        self.fig.savefig(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')
                    except Exception as e:
                        self.u.textBrowser_2.append(f"     >>>>>>>>>> {str(e)} <<<<<<<<<<")

                    pd.DataFrame(
                        {
                            '#CC': monos,
                            'Energy': CC2Eng(monos),
                            'xas_on': xas_on,
                            'xas_off': xas_off,
                            'err_on': err_on,
                            'err_off': err_off,
                            'num_shots_on': np.array(shots_on),
                            'num_shots_off': np.array(shots_off),
                            'I0_on': I0_on,
                            'I0_off': I0_off,
                            'If_on': If_on,
                            'If_off': If_off,
                            'laser_pd_on': np.array(laser_pd_on),
                            'laser_pd_off': np.array(laser_pd_off),
                        }
                    ).to_csv(self.path_to_data + '/' + f'r{self.current_rnum}_escan.csv', sep=' ', index=False)
                    # self.takeScreenshot(self.path_to_data)
                    outdata = {'scan_axis': CC2Eng(monos),
                            'energy': CC2Eng(monos),
                            'delay':  np.ones(monos.size)*(delays[0]/150),
                            'xas_on': xas_on,
                            'xas_off': xas_off,
                            'diff' : xas_on - xas_off,
                            'err_on': err_on,
                            'err_off': err_off,
                            'err_diff': np.sqrt(err_on**2+err_off**2),
                            'Nshots_on': np.array(shots_on),
                            'Nshots_off': np.array(shots_off),
                            'I0_on': I0_on,
                            'I0_off': I0_off,
                            'If_on': If_on,
                            'If_off': If_off,
                            'laser_pd_on': np.array(laser_pd_on),
                            'laser_pd_off': np.array(laser_pd_off),
                        }

                    save_as_9809format(self.path_to_data,self.current_rnum,outdata,'energy')

                else:
                    motor_names = [_m.replace('xfel_bl_3_st_2_', '') for _m in motors]
                    idx = np.argmax(len_motor_values)
                    m_label = motor_names[idx]
                    for m in motor_values[idx]:
                        Izero = data_off['I0'].values[data_off[m_label].values == m]
                        Iflo = data_off['If'].values[data_off[m_label].values == m]
                        TF = (~np.isnan(Izero)) * (~np.isnan(Iflo) * (Izero > I0_ll) * (Izero < I0_ul) * (Iflo > If_ll) * (Iflo < If_ul))
                        xas_off.append(Iflo[TF].sum() / Izero[TF].sum())
                        std, N = np.std(Iflo[TF] / Izero[TF]), (TF * 1).sum()
                        err_off.append(std / np.sqrt(N))
                        shots_off.append(N)

                        I0_off.append(Izero[TF].sum())
                        If_off.append(Iflo[TF].sum())

                        ######### laser pd ##########
                        sig = data_off[label].values[data_off[m_label].values == m]

                        laser_pd_off.append(np.nanmean(sig[TF]))

                        Izero = data_on['I0'].values[data_on[m_label].values == m]
                        Iflo = data_on['If'].values[data_on[m_label].values == m]
                        TF = (~np.isnan(Izero)) * (~np.isnan(Iflo) * (Izero > I0_ll) * (Izero < I0_ul) * (Iflo > If_ll) * (Iflo < If_ul))
                        xas_on.append(Iflo[TF].sum() / Izero[TF].sum())
                        std, N = np.std(Iflo[TF] / Izero[TF]), (TF * 1).sum()
                        err_on.append(std / np.sqrt(N))
                        shots_on.append(N)

                        I0_on.append(Izero[TF].sum())
                        If_on.append(Iflo[TF].sum())

                        ######### laser pd ##########
                        sig = data_on[label].values[data_on[m_label].values == m]
                        laser_pd_on.append(np.nanmean(sig[TF]))

                    xas_off = np.array(xas_off)
                    xas_on = np.array(xas_on)
                    err_off = np.array(err_off)
                    err_on = np.array(err_on)

                    print(sig)

                    I0_on, I0_off, If_on, If_off = np.array(I0_on),np.array(I0_off),np.array(If_on),np.array(If_off)

                    xvalues = motor_values[np.argmax(len_motor_values)]
                    # self.plot_xas.clear()
                    # self.plot_intensity.clear()
                    self.plot_xas.addCurve(xvalues, xas_off, linewidth=2, legend='Off')
                    self.plot_xas.addCurve(xvalues, xas_on, linewidth=2, legend='On')
                    self.plot_xas.setGraphXLabel('motor /pls')
                    self.plot_xas.setGraphYLabel('XAS')
                    self.plot_xas.setGraphYLabel('$\Delta$XAS', axis='right')
                    self.plot_xas.addCurve(xvalues, xas_on - xas_off, yaxis='right', linewidth=2,
                                           legend='diff')
                    self.plot_intensity.addCurve(xvalues, I0_off, linewidth=2, legend='I0: off')
                    self.plot_intensity.addCurve(xvalues, I0_on, linewidth=2, legend='I0: on')
                    self.plot_intensity.addCurve(xvalues, If_off, yaxis='right', linewidth=2,
                                                 legend='If: off')
                    self.plot_intensity.addCurve(xvalues, If_on, yaxis='right', linewidth=2,
                                                 legend='If: on')
                    self.plot_intensity.setGraphXLabel('motor /pls')
                    self.plot_intensity.setGraphYLabel('I0')
                    self.plot_intensity.setGraphYLabel('If', axis='right')

                    self.plot_xas.setGraphTitle(f'run{self.current_rnum}')
                    self.plot_intensity.setGraphTitle(f'run{self.current_rnum}')
                    # self.plot_xas.saveGraph(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')
                    
                    """ Save plots uing matplotlib """
                    try:
                        for _ax in [self.ax[0],self.ax[1],self.ax2, self.ax3]:
                            _ax.clear()
                        self.ax[0].set_title('XAS')
                        self.ax[0].set_xlabel('motor /pls')
                        self.ax[0].set_ylabel('XAS')
                        self.ax2.set_ylabel('$\Delta$XAS')
                        self.ax[0].plot(xvalues, xas_off, '-o', markersize=2, label='Off')
                        self.ax[0].plot(xvalues, xas_on, '-o', markersize=2, label='On')
                        self.ax2.plot(xvalues, xas_on-xas_off, '-o', color='C2', markersize=2, label='diff')
                        self.ax[1].set_title('Intensity')
                        self.ax[1].set_xlabel('motor /pls')
                        self.ax[1].set_ylabel('I0')
                        self.ax3.set_ylabel('If')
                        self.ax[1].plot(xvalues, I0_off, linewidth=2,label='I0: off')
                        self.ax[1].plot(xvalues, I0_on, linewidth=2,label='I0: on')
                        self.ax3.plot(xvalues, If_off,linewidth=2,color='C7', label='If: off')
                        self.ax3.plot(xvalues, If_on,linewidth=2,color='C3', label='If: on')
                        self.fig.tight_layout()
                        self.fig.savefig(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')
                    except Exception as e:
                        self.u.textBrowser_2.append(f"     >>>>>>>>>> {str(e)} <<<<<<<<<<")

                    pd.DataFrame(
                        {
                            '#motor': xvalues,
                            'xas_on': xas_on,
                            'xas_off': xas_off,
                            'err_on': err_on,
                            'err_off': err_off,
                            'num_shots_on': np.array(shots_on),
                            'num_shots_off': np.array(shots_off),
                            'I0_on': I0_on,
                            'I0_off': I0_off,
                            'If_on': If_on,
                            'If_off': If_off,
                            'laser_pd_on': np.array(laser_pd_on),
                            'laser_pd_off': np.array(laser_pd_off),
                        }
                    ).to_csv(self.path_to_data + '/' + f'r{self.current_rnum}_mscan.csv',sep=' ', index=False)

                    _motorname = 'xfel_bl_3_st_2_' + motor_names[idx]
                    if _motorname == self.motorlist['delay']:
                        outdata = {'scan_axis': xvalues/150,
                                   'energy': CC2Eng(monos[0])*np.ones(xvalues.size),
                                   'delay': xvalues/150,
                                   'xas_on': xas_on,
                                   'xas_off': xas_off,
                                   'diff' : xas_on - xas_off,
                                    'err_on': err_on,
                                    'err_off': err_off,
                                    'err_diff': np.sqrt(err_on**2+err_off**2),
                                   'Nshots_on': np.array(shots_on),
                                   'Nshots_off': np.array(shots_off),
                                   'I0_on': I0_on,
                                   'I0_off': I0_off,
                                   'If_on': If_on,
                                   'If_off': If_off,
                                   }
                        save_as_9809format(self.path_to_data,self.current_rnum,outdata,'delay')
                    else:
                        outdata = {'scan_axis': xvalues ,
                                   'energy': CC2Eng(monos[0]) * np.ones(xvalues.size),
                                   'delay': delays[0]* np.ones(xvalues.size) / 150,
                                   'xas_on': xas_on,
                                   'xas_off': xas_off,
                                   'diff' : xas_on - xas_off,
                                    'err_on': err_on,
                                    'err_off': err_off,
                                    'err_diff': np.sqrt(err_on**2+err_off**2),
                                   'Nshots_on': np.array(shots_on),
                                   'Nshots_off': np.array(shots_off),
                                   'I0_on': I0_on,
                                   'I0_off': I0_off,
                                   'If_on': If_on,
                                   'If_off': If_off,
                                   }
                        save_as_9809format(self.path_to_data, self.current_rnum, outdata, motor_labels[idx])
                    
                self.u.textBrowser_2.append(f"     >>>>>>>>>> Post processing: {time.time() - stime: .1f} s <<<<<<<<<<")


            elif os.path.isfile(self.path_to_data+'/'+f'laserall_r{self.current_rnum}.csv'):
                self.led_pp.setValue(False)
                self.led_static.setValue(True)

                self.u.textBrowser_2.append("     >>>>>>>>>> Post processing <<<<<<<<<<")
                self.u.textBrowser_2.append('     ########## Static ##########')
                df = pd.read_csv(self.path_to_data + '/' + f'laserall_r{self.current_rnum}.csv')

                _df = {
                    'Tag': [],
                    'mono': [],
                    sI0_1: [],
                    sI0_2: [],
                    sIf: [],
                }
                for _m in motors:
                    _df[_m.replace('xfel_bl_3_st_2_', '')] = []
                for i, tag in enumerate(df['#Tag'].values):
                    _df['Tag'].append(tag)
                    _df['mono'].append(int(df['mono'].values[i].replace('pulse', '')))
                    for _m in motors:
                        _df[_m.replace('xfel_bl_3_st_2_', '')].append(
                            int(df[_m.replace('xfel_bl_3_st_2_', '')].values[i].replace('pulse', '')))

                    ######### pd: I0_1 ##########
                    if ('not-converged' in df[sI0_1].values[i]) or ('saturated' in df[sI0_1].values[i]):
                        _df[sI0_1].append(np.nan)
                    else:
                        _df[sI0_1].append(float(df[sI0_1].values[i].replace('V', '')))

                    ######### pd: I0_2 ##########
                    if ('not-converged' in df[sI0_2].values[i]) or ('saturated' in df[sI0_2].values[i]):
                        _df[sI0_2].append(np.nan)
                    else:
                        _df[sI0_2].append(float(df[sI0_2].values[i].replace('V', '')))

                    ######### pd: If ##########
                    if ('not-converged' in df[sIf].values[i]) or ('saturated' in df[sIf].values[i]):
                        _df[sIf].append(np.nan)
                    else:
                        _df[sIf].append(float(df[sIf].values[i].replace('V', '')))

                    ######### pd: laser ########
                    _df[label] = []
                    if ('not-converged' in df[label].values[i]) or ('saturated' in df[label].values[i]):
                        _df[label].append(np.nan)
                    else:
                        _df[label].append(float(df[label].values[i].replace('V', '')))

                dfout = {
                    'mono': np.array(_df['mono']),
                    'I0': (np.array(_df[sI0_1]) + np.array(_df[sI0_2])) / 2,
                    'If': np.array(_df[sIf])
                }
                dfout[label] = _df[label]

                for _m in motors:
                    dfout[_m.replace('xfel_bl_3_st_2_', '')] = np.array(_df[_m.replace('xfel_bl_3_st_2_', '')])

                data_off = pd.DataFrame(
                    dfout,
                    index=_df['Tag']
                )
                data_off.to_hdf(self.path_to_data + '/' + f'laserall_r{self.current_rnum}.ph5', key='data')

                monos = np.unique(data_off['mono'].values)
                motor_values = np.array([np.unique(data_off[_m.replace('xfel_bl_3_st_2_', '')].values) for _m in motors])
                len_motor_values = np.array([arr.size for arr in motor_values])

                xas_off, err_off = [], []
                I0_off, If_off, shots_off = [], [], []
                if monos.size > 2:
                    for m in monos:
                        Izero = data_off['I0'].values[data_off['mono'].values == m]
                        Iflo = data_off['If'].values[data_off['mono'].values == m]
                        TF = (~np.isnan(Izero)) * (
                                    ~np.isnan(Iflo) * (Izero > I0_ll) * (Izero < I0_ul) * (Iflo > If_ll) * (Iflo < If_ul))
                        xas_off.append(Iflo[TF].sum() / Izero[TF].sum())
                        std, N = np.std(Iflo[TF] / Izero[TF]), (TF * 1).sum()
                        err_off.append(std / np.sqrt(N))
                        shots_off.append(N)

                        I0_off.append(Izero[TF].sum())
                        If_off.append(Iflo[TF].sum())

                    xas_off = np.array(xas_off)
                    err_off = np.array(err_off)

                    I0_off, If_off = np.array(I0_off),  np.array(If_off)


                    self.plot_xas.addCurve(CC2Eng(monos), xas_off, linewidth=2, legend='Off')
                    self.plot_xas.setGraphXLabel('Energy /eV')
                    self.plot_xas.setGraphYLabel('XAS')

                    self.plot_intensity.addCurve(CC2Eng(monos), I0_off, linewidth=2, legend='I0: off')
                    self.plot_intensity.addCurve(CC2Eng(monos), If_off, yaxis='right', linewidth=2, legend='If: off')
                    self.plot_intensity.setGraphXLabel('Energy /eV')
                    self.plot_intensity.setGraphYLabel('I0')
                    self.plot_intensity.setGraphYLabel('If', axis='right')

                    self.plot_xas.setGraphTitle(f'run{self.current_rnum}')
                    self.plot_intensity.setGraphTitle(f'run{self.current_rnum}')
                    # self.plot_xas.saveGraph(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')

                    """ Save plots uing matplotlib """
                    try:
                        for _ax in [self.ax[0], self.ax[1], self.ax2, self.ax3]:
                            _ax.clear()
                        self.ax[0].set_title('XAS')
                        self.ax[0].set_xlabel('Energy /eV')
                        self.ax[0].set_ylabel('XAS')
                        self.ax2.set_ylabel('$\Delta$XAS')
                        self.ax[0].plot(CC2Eng(monos), xas_off, '-o', markersize=2, label='Off')
                        self.ax[1].set_title('Intensity')
                        self.ax[1].set_xlabel('Energy /eV')
                        self.ax[1].set_ylabel('I0')
                        self.ax3.set_ylabel('If')
                        self.ax[1].plot(CC2Eng(monos), I0_off, linewidth=2, label='I0: off')
                        self.ax3.plot(CC2Eng(monos), If_off, linewidth=2, color='C7', label='If: off')
                        self.fig.tight_layout()
                        self.fig.savefig(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')
                    except Exception as e:
                        self.u.textBrowser_2.append(f"     >>>>>>>>>> {str(e)} <<<<<<<<<<")

                    pd.DataFrame(
                        {
                            '#CC': monos,
                            'Energy': CC2Eng(monos),
                            'xas_off': xas_off,
                            'err_off': err_off,
                            'num_shots_off': np.array(shots_off),
                            'I0_off': I0_off,
                            'If_off': If_off,
                        }
                    ).to_csv(self.path_to_data + '/' + f'r{self.current_rnum}_escan_static.csv', sep=' ', index=False)
                    # self.takeScreenshot(self.path_to_data)
                else:
                    motor_names = [_m.replace('xfel_bl_3_st_2_', '') for _m in motors]
                    idx = np.argmax(len_motor_values)
                    m_label = motor_names[idx]
                    for m in motor_values[idx]:
                        Izero = data_off['I0'].values[data_off[m_label].values == m]
                        Iflo = data_off['If'].values[data_off[m_label].values == m]
                        TF = (~np.isnan(Izero)) * (
                                    ~np.isnan(Iflo) * (Izero > I0_ll) * (Izero < I0_ul) * (Iflo > If_ll) * (Iflo < If_ul))
                        xas_off.append(Iflo[TF].sum() / Izero[TF].sum())
                        std, N = np.std(Iflo[TF] / Izero[TF]), (TF * 1).sum()
                        err_off.append(std / np.sqrt(N))
                        shots_off.append(N)

                        I0_off.append(Izero[TF].sum())
                        If_off.append(Iflo[TF].sum())

                    xas_off = np.array(xas_off)
                    err_off = np.array(err_off)


                    I0_off, If_off = np.array(I0_off), np.array(If_off)

                    xvalues = motor_values[np.argmax(len_motor_values)]
                    # self.plot_xas.clear()
                    # self.plot_intensity.clear()
                    self.plot_xas.addCurve(xvalues, xas_off, linewidth=2, legend='Off')
                    self.plot_xas.setGraphXLabel('motor /pls')
                    self.plot_xas.setGraphYLabel('XAS')

                    self.plot_intensity.addCurve(xvalues, I0_off, linewidth=2, legend='I0: off')
                    self.plot_intensity.addCurve(xvalues, If_off, yaxis='right', linewidth=2,
                                                 legend='If: off')
                    self.plot_intensity.setGraphXLabel('motor /pls')
                    self.plot_intensity.setGraphYLabel('I0')
                    self.plot_intensity.setGraphYLabel('If', axis='right')

                    self.plot_xas.setGraphTitle(f'run{self.current_rnum}')
                    self.plot_intensity.setGraphTitle(f'run{self.current_rnum}')
                    # self.plot_xas.saveGraph(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')

                    """ Save plots uing matplotlib """
                    try:
                        for _ax in [self.ax[0], self.ax[1], self.ax2, self.ax3]:
                            _ax.clear()
                        self.ax[0].set_title('XAS')
                        self.ax[0].set_xlabel('motor /pls')
                        self.ax[0].set_ylabel('XAS')
                        self.ax2.set_ylabel('$\Delta$XAS')
                        self.ax[0].plot(xvalues, xas_off, '-o', markersize=2, label='Off')
                        self.ax[1].set_title('Intensity')
                        self.ax[1].set_xlabel('motor /pls')
                        self.ax[1].set_ylabel('I0')
                        self.ax3.set_ylabel('If')
                        self.ax[1].plot(xvalues, I0_off, linewidth=2, label='I0: off')
                        self.ax3.plot(xvalues, If_off, linewidth=2, color='C7', label='If: off')
                        self.fig.tight_layout()
                        self.fig.savefig(self.path_to_data + '/' + f'r{self.current_rnum}_plot.png')
                    except Exception as e:
                        self.u.textBrowser_2.append(f"     >>>>>>>>>> {str(e)} <<<<<<<<<<")

                    pd.DataFrame(
                        {
                            '#motor': xvalues,
                            'xas_off': xas_off,
                            'err_off': err_off,
                            'num_shots_off': np.array(shots_off),
                            'I0_off': I0_off,
                            'If_off': If_off,
                        }
                    ).to_csv(self.path_to_data + '/' + f'r{self.current_rnum}_mscan.csv',
                             sep=' ', index=False)
                    # self.takeScreenshot(self.path_to_data)
                self.u.textBrowser_2.append(f"     >>>>>>>>>> Post processing: {time.time() - stime: .1f} s <<<<<<<<<<")

            self.current_rnum = value

    def start_stop_client(self):
        print (self.client.is_active)
        if self.client.is_active:
            self.client.stop()
        else:
            if not os.path.isdir(self.u.textBrowser.toPlainText()):
                msg('Please set the output path').exec_()
                self.u.pB_run.toggle()
                return
            else:
                BL = self.u.sB_BL.value()
                run_start, run_end = self.u.sB_RN_start.value(), self.u.sB_RN_end.value()
                device_list = ['xfel_bl_3_st_1_motor_3/position']
                device_list += [self.motorlist[self.u.listWidget.item(n).text()] + '/position' for n in
                                range(self.u.listWidget.count()) if self.u.listWidget.item(n).isSelected()]
                device_list += [f'xfel_bl_3_st_2_pd_user_{j}_fitting_peak/voltage' for j in range(1, 16) if getattr(self.u, f"pdI0_{j}").isChecked()] + \
                               [f'xfel_bl_3_st_2_pd_user_{j}_fitting_peak/voltage' for j in range(1, 16) if getattr(self.u, f"pdI_{j}").isChecked()]
                device_list += [self.laser_pd]
                print (device_list)
                self.num_pdlist = [j for j in range(1, 16) if getattr(self.u, f"pdI0_{j}").isChecked()] + \
                                  [j for j in range(1, 16) if getattr(self.u, f"pdI_{j}").isChecked()]
                outpath = self.u.textBrowser.toPlainText()
                self.current_rnum = self.u.sB_RN_start.value()
                self.client.set_endpoint(run_start,run_end,device_list,outpath)
                self.plot_xas.clear()
                self.plot_intensity.clear()
                self.u.textBrowser_2.clear()
                self.client.start()
        
if __name__ == '__main__':
    window = MainWindow()
    sys.exit(app.exec_())
