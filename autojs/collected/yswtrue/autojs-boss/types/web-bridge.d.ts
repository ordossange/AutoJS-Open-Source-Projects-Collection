declare const MyAutoxBridge: {
  invoke: (cmd: string, args?: any, callback?: (data: any) => void) => void
  callback: (data: { callId: number, args: any }) => void
}
