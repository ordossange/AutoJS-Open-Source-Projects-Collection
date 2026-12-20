declare module 'unzipper' {
  interface File {
    path: string;
    type: string;
    buffer(): Promise<Buffer>;
  }

  interface Directory {
    files: File[];
    extract(options: { path: string; concurrency?: number }): Promise<void>;
  }

  const unzipper: {
    Open: {
      buffer(buffer: Buffer): Promise<Directory>;
    };
  };

  export default unzipper;
}
