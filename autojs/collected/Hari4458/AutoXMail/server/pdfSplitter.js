const { PDFDocument } = require('pdf-lib');

/**
 * Splits a multi-page PDF buffer into individual 1-page PDF buffers.
 * @param {Buffer} pdfBuffer - The uploaded original PDF file buffer.
 * @returns {Promise<Array<{ pageIndex: number, pdfBytes: Uint8Array, pageCount: number }>>}
 */
async function splitPdfPages(pdfBuffer) {
  try {
    const srcDoc = await PDFDocument.load(pdfBuffer);
    const totalPages = srcDoc.getPageCount();
    const splitPages = [];

    for (let i = 0; i < totalPages; i++) {
      const subDoc = await PDFDocument.create();
      const [copiedPage] = await subDoc.copyPages(srcDoc, [i]);
      subDoc.addPage(copiedPage);
      const pdfBytes = await subDoc.save();
      splitPages.push({
        pageIndex: i + 1,
        pdfBytes: Buffer.from(pdfBytes),
        pageCount: totalPages,
      });
    }

    return splitPages;
  } catch (error) {
    console.error('Error splitting PDF pages:', error);
    throw new Error(`Failed to parse or split PDF document: ${error.message}`);
  }
}

/**
 * Quick inspect function to get PDF page count without full split.
 * @param {Buffer} pdfBuffer 
 * @returns {Promise<number>}
 */
async function getPdfPageCount(pdfBuffer) {
  try {
    const srcDoc = await PDFDocument.load(pdfBuffer);
    return srcDoc.getPageCount();
  } catch (error) {
    throw new Error(`Invalid PDF file: ${error.message}`);
  }
}

module.exports = {
  splitPdfPages,
  getPdfPageCount
};
