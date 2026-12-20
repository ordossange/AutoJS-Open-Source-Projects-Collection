from silx.gui import qt
from silx.gui.console import IPythonWidget

app = qt.QApplication([])

console = IPythonWidget()
console.show()

app.exec()