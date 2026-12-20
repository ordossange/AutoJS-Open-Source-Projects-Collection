/**
 * 将 调用 aj 封装为 Promise
 * @param aj_fn_name 函数名
 */
export function invokeFn<T = any>(aj_fn_name: string): Promise<T>
/**
 * 将 调用 aj 封装为 Promise
 * @param aj_fn_name 函数名 / 字符串代码
 * @param data 参数 / "[code]"
 */
export function invokeFn<T = any>(aj_fn_name: string, data: any): Promise<T>
/**
 * 将 调用 aj 封装为 Promise
 * @param aj_fn_name 函数名
 * @param data 参数数组 (例如：[ 1,"hh",false ])
 */
export function invokeFn<T = any>(aj_fn_name: string, data: any[]): Promise<T>
export function invokeFn<T = any>(aj_fn_name: string, data: any | any[] = undefined) {
  return new Promise<T>((resolve, reject) => {
    MyAutoxBridge.invoke(aj_fn_name, data, (r: T & { __message: string }) => {
      if (r?.__message)
        reject(r.__message)
      else resolve(r)
    })
  })
}

/**
 * 执行 aj 支持的代码
 * @param code 代码(函数体)
 */
export async function execCode<T = any>(code: string) {
  return await invokeFn<T>(code, '[code]')
}
