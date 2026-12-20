import DeviceApi from './service/device';
import ScriptApi from './service/script';
import ImageApi from './service/images';

const modules = [
  // 导入模块放到这里
  DeviceApi,
  ScriptApi,
  ImageApi
] as { [key: string]: Function }[]

const apis = [];
for (const module of modules) {
  apis.push(...Object.keys(module).map((key) => {
    console.log('name', key);
    return {
      name: key,
      callback: (params: string, cb: (data: string) => void) => {
        cb(module[key](params));
      }
    }
  }))
}

module.exports = apis
