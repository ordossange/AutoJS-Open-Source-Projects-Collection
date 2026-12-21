var script = 'toast(\'Hello, SystemHelper\');' +
    'sleep(3000);' +
    'toast(\'略略略\');';
var execution = engines.execScript('Hello', script);
sleep(1000);
execution.getEngine().forceStop();
