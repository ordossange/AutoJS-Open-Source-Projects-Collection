declare namespace paddle {
  //function ocr(img: Image, path: string): Array<any>;
  function ocr(img: Image, cputThreadNum?: number, useSlim?: boolean): Array<any>;
  function ocrText(img: Image, cpuThreadNum?:number, useSlim?: boolean): Array<any>;
  function release(): void;
}
