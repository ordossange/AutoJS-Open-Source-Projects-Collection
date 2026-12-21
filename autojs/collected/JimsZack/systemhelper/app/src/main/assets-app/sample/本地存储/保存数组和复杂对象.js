var storage = storages.create('SystemHelper例子:复杂数据');
var arr = [ 1, 4, 2, 5 ];
var obj = {
    name: 'SystemHelper',
    url: 'systemhelper.010124.xyz',
};
// 保存
storage.put('arr', arr);
storage.put('obj', obj);

console.show();
// 取出
log('arr = ', storage.get('arr'));
log('obj = ', storage.get('obj'));
