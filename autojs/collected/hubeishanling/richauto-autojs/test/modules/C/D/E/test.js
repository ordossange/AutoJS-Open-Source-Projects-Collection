 var bytes = $registry.getDecryptedBytes('../../bus1.jpg');
 toastLog('读取的路径是否为空:'+(bytes == null))
 let img = images.read('../../bus1.jpg')
  toastLog('img读取的路径是否为空:'+(img == null))