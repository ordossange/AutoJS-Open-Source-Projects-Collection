import logo from "./assets/iicon.png";
import ImageArray from "./ImageRender";

import { useLocation, useNavigate } from "react-router-dom";
import { useEffect, useId, useState } from "react";

import { PDFDocument, ParseSpeeds, rgb } from "pdf-lib";

import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

const MAX_SIZE_B = 104857600;

function shortenBytes(n) {
  const k = n > 0 ? Math.floor(Math.log2(n) / 10) : 0;
  const rank = (k > 0 ? "KMGT"[k - 1] : "") + "b";
  const count = Math.floor(n / Math.pow(1024, k));
  return count + rank;
}

function NavBar({ prev, next, loading = false }) {
  return (
    <>
      <div className="flex  justify-between py-2 lg:px-6 px-1 bg-gradient-to-r from-slate-500 to-slate-700">
        <button
          className=" bg-gray-900 text-white rounded-lg p-2   hover:bg-gray-800 hover:text-white px-3"
          onClick={prev}
        >
          <div className="flex flex-row align-middle">
            <svg
              className="w-5 mr-2"
              fill="currentColor"
              viewBox="0 0 20 20"
              xmlns="http://www.w3.org/2000/svg"
            >
              <path
                fillRule="evenodd"
                d="M7.707 14.707a1 1 0 01-1.414 0l-4-4a1 1 0 010-1.414l4-4a1 1 0 011.414 1.414L5.414 9H17a1 1 0 110 2H5.414l2.293 2.293a1 1 0 010 1.414z"
                clipRule="evenodd"
              ></path>
            </svg>
            <span className="">Upload</span>
          </div>
        </button>

        <img src={logo} className="h-10 py-2.5 " />

        <button
          className=" bg-gray-900 text-white rounded-lg py-2   hover:bg-gray-800 hover:text-white px-3"
          onClick={next}
        >
          <div className="flex flex-row align-middle">
            <span className="">Preview</span>
            {!loading ? (
              <svg
                className="w-5 ml-2"
                fill="currentColor"
                viewBox="0 0 20 20"
                xmlns="http://www.w3.org/2000/svg"
              >
                <path
                  fillRule="evenodd"
                  d="M12.293 5.293a1 1 0 011.414 0l4 4a1 1 0 010 1.414l-4 4a1 1 0 01-1.414-1.414L14.586 11H3a1 1 0 110-2h11.586l-2.293-2.293a1 1 0 010-1.414z"
                  clipRule="evenodd"
                ></path>
              </svg>
            ) : (
              <div className="pl-4">
                <svg
                  aria-hidden="true"
                  className="w-6 h-6 text-gray-200 animate-spin dark:text-gray-600 fill-blue-600"
                  viewBox="0 0 100 101"
                  fill="none"
                  xmlns="http://www.w3.org/2000/svg"
                >
                  <path
                    d="M100 50.5908C100 78.2051 77.6142 100.591 50 100.591C22.3858 100.591 0 78.2051 0 50.5908C0 22.9766 22.3858 0.59082 50 0.59082C77.6142 0.59082 100 22.9766 100 50.5908ZM9.08144 50.5908C9.08144 73.1895 27.4013 91.5094 50 91.5094C72.5987 91.5094 90.9186 73.1895 90.9186 50.5908C90.9186 27.9921 72.5987 9.67226 50 9.67226C27.4013 9.67226 9.08144 27.9921 9.08144 50.5908Z"
                    fill="currentColor"
                  />
                  <path
                    d="M93.9676 39.0409C96.393 38.4038 97.8624 35.9116 97.0079 33.5539C95.2932 28.8227 92.871 24.3692 89.8167 20.348C85.8452 15.1192 80.8826 10.7238 75.2124 7.41289C69.5422 4.10194 63.2754 1.94025 56.7698 1.05124C51.7666 0.367541 46.6976 0.446843 41.7345 1.27873C39.2613 1.69328 37.813 4.19778 38.4501 6.62326C39.0873 9.04874 41.5694 10.4717 44.0505 10.1071C47.8511 9.54855 51.7191 9.52689 55.5402 10.0491C60.8642 10.7766 65.9928 12.5457 70.6331 15.2552C75.2735 17.9648 79.3347 21.5619 82.5849 25.841C84.9175 28.9121 86.7997 32.2913 88.1811 35.8758C89.083 38.2158 91.5421 39.6781 93.9676 39.0409Z"
                    fill="currentFill"
                  />
                </svg>
              </div>
            )}
          </div>
        </button>
      </div>
    </>
  );
}

function NameInput({ setName, current }) {
  return (
    <>
      <div className="py-3 px-6">
        <input
          type="text"
          className="shadow-lg bg-gray-50 border border-gray-300 text-gray-900 text-sm rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-full p-2.5 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500"
          placeholder="Name"
          value={current}
          onChange={(event) => setName(event.target.value)}
          required
        />
      </div>
    </>
  );
}

function ImageSelector({ updatePos }) {
  return (
    <>
      <div className="flex pr-5">
        <p className="text-2xl text-gray-900 dark:text-white px-6">
          Image Positioning:
        </p>
        <div className="space-y-2 py-2">
          <ImageArray updatePos={updatePos} />
          {/* <button className="w-full bg-gray-900 text-white rounded-lg py-2  hover:bg-gray-800 hover:text-white px-3">
            Change
          </button> */}
        </div>
      </div>
    </>
  );
}

function PrintType({ setCol, current }) {
  return (
    <>
      <div className="py-2 pl-6 flex justify-start">
        <div className="grid grid-cols-2 gap-2 rounded-xl bg-gray-200 ">
          <div>
            <input
              type="radio"
              name="option"
              id="1"
              value="1"
              className="peer hidden"
              checked={!current}
              onClick={() => setCol(false)}
            />
            <label
              htmlFor="1"
              className="inline-block cursor-pointer select-none rounded-xl
               py-3 px-6 text-center peer-checked:bg-slate-900 peer-checked:font-bold peer-checked:text-white"
            >
              B/W <code className="text-sm">3rs/page</code>
            </label>
          </div>

          <div>
            <input
              type="radio"
              name="option"
              id="2"
              value="2"
              className="peer hidden"
              checked={current}
              onClick={() => setCol(true)}
            />
            <label
              htmlFor="2"
              className="inline-block  cursor-pointer select-none rounded-xl py-3 px-3
              text-center peer-checked:bg-slate-900 peer-checked:font-bold peer-checked:text-white   peer-checked:bg-gradient-to-r from-blue-500 to-purple-600"
            >
              Colour <code className="text-sm">10rs/page</code>
            </label>
          </div>
        </div>
      </div>
    </>
  );
}

function B2B({ setb2b, current }) {
  return (
    <>
      <div className="flex py-2 px-6">
        <div className="flex items-center h-5">
          <input
            id="helper-checkbox"
            aria-describedby="helper-checkbox-text"
            type="checkbox"
            checked={current}
            value=""
            onClick={() => setb2b()}
            className="w-4 h-4 text-gray-600 bg-gray-100 border-gray-300 rounded focus:ring-0 focus:ring-offset-0 focus:outline focus:outline-0"
          />
        </div>
        <div className="ms-2 text-sm">
          <label
            htmlFor="helper-checkbox"
            className="font-medium text-gray-900 dark:text-gray-300"
          >
            Print pages back to back
          </label>
          <p
            id="helper-checkbox-text"
            className="text-xs font-normal text-gray-500 dark:text-gray-300"
          >
            Total pages will remain the same.
          </p>
        </div>
      </div>
    </>
  );
}

function FileList({ files, deletor, countUpdator }) {
  return (
    <>
      <div className="mt-4 flex max-h-[400px] w-full flex-col overflow-y-scroll">
        {files.map((file) => {
          return (
            <div className="grid-cols-4 group flex   items-center gap-x-5 rounded-md px-2.5 py-2 transition-all duration-75 hover:bg-green-100">
              <div className="flex h-12 w-12 items-center rounded-lg bg-gray-200 text-black group-hover:bg-green-200">
                <span className="tag w-full text-center text-lg font-medium text-gray-700 group-hover:text-green-900 px-2">
                  {file.ftype.split("/")[1].toUpperCase()}
                </span>
              </div>

              <div className="flex flex-col items-start justify-evenly font-semibold text-gray-600">
                <p className="">{file.name}</p>
                <span className="text-sm font-light text-gray-400">
                  {(file.pages ? `${file.pages} pages` : "...") +
                    ` · ${shortenBytes(file.file.size)}`}
                </span>
              </div>

              <div className="ml-auto lg:pr-10">
                <div className="ml-1">
                  <div className="relative flex items-center">
                    <button
                      type="button"
                      onClick={() => countUpdator(file.id, -1)}
                      className="flex-shrink-0 bg-gray-100 dark:bg-gray-700 dark:hover:bg-gray-600 dark:border-gray-600 hover:bg-gray-200 inline-flex items-center justify-center border border-gray-300 rounded-md h-5 w-5 focus:ring-gray-100 dark:focus:ring-gray-700 focus:ring-2 focus:outline-none"
                    >
                      <svg
                        className="w-2.5 h-2.5 text-gray-900 dark:text-white"
                        aria-hidden="true"
                        xmlns="http://www.w3.org/2000/svg"
                        fill="none"
                        viewBox="0 0 18 2"
                      >
                        <path
                          stroke="currentColor"
                          stroke-linecap="round"
                          stroke-linejoin="round"
                          stroke-width="2"
                          d="M1 1h16"
                        />
                      </svg>
                    </button>
                    <input
                      type="text"
                      data-input-counter
                      className="flex-shrink-0 text-gray-900 dark:text-white border-0 bg-transparent text-sm font-normal focus:outline-none focus:ring-0 max-w-[2.5rem] text-center"
                      placeholder=""
                      value={file.count}
                      required
                      disabled
                    />
                    <button
                      type="button"
                      onClick={() => countUpdator(file.id, 1)}
                      className="flex-shrink-0 bg-gray-100 dark:bg-gray-700 dark:hover:bg-gray-600 dark:border-gray-600 hover:bg-gray-200 inline-flex items-center justify-center border border-gray-300 rounded-md h-5 w-5 focus:ring-gray-100 dark:focus:ring-gray-700 focus:ring-2 focus:outline-none"
                    >
                      <svg
                        className="w-2.5 h-2.5 text-gray-900 dark:text-white"
                        aria-hidden="true"
                        xmlns="http://www.w3.org/2000/svg"
                        fill="none"
                        viewBox="0 0 18 18"
                      >
                        <path
                          stroke="currentColor"
                          stroke-linecap="round"
                          stroke-linejoin="round"
                          stroke-width="2"
                          d="M9 1v16M1 9h16"
                        />
                      </svg>
                    </button>
                  </div>
                </div>
                <button
                  className="flex items-center justify-center h-7 w-24 rounded-full bg-red-500 text-white hover:bg-red-600 focus:outline-none"
                  onClick={() => deletor(file.id)}
                >
                  <svg
                    xmlns="http://www.w3.org/2000/svg"
                    className="h-4 w-4 mr-1"
                    fill="none"
                    viewBox="0 0 24 24"
                    stroke="currentColor"
                  >
                    <path
                      strokeLinecap="round"
                      strokeLinejoin="round"
                      strokeWidth="2"
                      d="M6 18L18 6M6 6l12 12"
                    />
                  </svg>
                  Delete
                </button>
              </div>
            </div>
          );
        })}
      </div>
    </>
  );
}

function parseFiles(files) {
  return Array.from(files).map((file) => ({
    file: file,
    name: file.name,
    size: file.size,
    ftype: file.type,
    count: 1,
    type: ["image/png", "image/jpeg"].includes(file.type)
      ? "image"
      : "document",
    id: useId(),
  }));
}

async function mergePdfs(files) {
  let pdfs = files
    .filter((item) => item.type == "document")
    .map((item) => item.file);
  console.log(pdfs);
  pdfs = await Promise.all(
    files.map(
      async (file) => await PDFDocument.load(await file.file.arrayBuffer())
    )
  );
  const mergedPdf = await PDFDocument.create();
  for (let pdf of pdfs) {
    let pages = await mergedPdf.copyPages(pdf, pdf.getPageIndices());
    pages.forEach((page) => mergedPdf.addPage(page));
  }
  return [await mergedPdf.save(), mergedPdf.getPageCount()];
}

async function firstPageDemo(bytes) {
  const pdfDoc = await PDFDocument.load(bytes, {
    parseSpeed: ParseSpeeds.Fastest,
  });
  const finalPdf = await PDFDocument.create();
  let pages = await finalPdf.copyPages(pdfDoc, [0]);
  pages.forEach((page) => finalPdf.addPage(page));
  return finalPdf.save();
}

const resizeToPageFormat = async (snapshot) => {
  const pdfDoc = await PDFDocument.load(snapshot, {
    parseSpeed: ParseSpeeds.Fastest,
  });

  const new_size = {
    width: 594.96,
    height: 841.92,
  };
  const new_size_ratio = Math.round((new_size.width / new_size.height) * 100);

  const pages = pdfDoc.getPages();
  pages.forEach((page) => {
    const { width, height } = page.getMediaBox();
    const size_ratio = Math.round((width / height) * 100);
    if (Math.abs(new_size_ratio - size_ratio) > 1) {
      page.setSize(new_size.width, new_size.height);
      const scale_content = Math.min(
        new_size.width / width,
        new_size.height / height
      );
      page.scaleContent(scale_content, scale_content);
      const scaled_diff = {
        width: Math.round(new_size.width - scale_content * width),
        height: Math.round(new_size.height - scale_content * height),
      };
      page.translateContent(
        Math.round(scaled_diff.width / 2),
        Math.round(scaled_diff.height / 2)
      );
    } else {
      page.scale(new_size.width / width, new_size.height / height);
    }
  });

  return await pdfDoc.save();
};

export default function Edit() {
  const location = useLocation();
  const navigate = useNavigate();
  let [files, updateFiles] = useState(
    location.state.from == "/preview"
      ? location.state.files
      : parseFiles(location.state.files)
  );

  let [colour, setColour] = useState(
    location.state.from == "/preview" ? location.state.colour : false
  );
  let [b2b, setB2B] = useState(
    location.state.from == "/preview" ? location.state.b2b : false
  );
  let [name, setName] = useState(
    location.state.from == "/preview" ? location.state.name : ""
  );

  console.log(files);
  function deleteFile(id) {
    updateFiles((prev) => {
      if (prev.length == 1) {
        toast.error("Cannot delete all files", {
          position: "top-left",
        });
        return prev;
      }
      return prev.filter((item) => item.id != id);
    });
  }

  function updateCount(id, change) {
    updateFiles((prev) => {
      let newList = prev.map((item) => {
        if (item.id != id) return item;
        item.count = Math.min(Math.max(item.count + change, 1), 5);
        return item;
      });

      if (
        newList
          .map((file) => Array(file.count).fill(file))
          .flat()
          .map((file) => file.file.size)
          .reduce((a, b) => a + b) > MAX_SIZE_B
      ) {
        toast.error("Max Size 100mb", {
          position: "top-left",
        });
        return prev;
      }
      return newList;
    });
  }

  useEffect(() => {
    (async () => {
      const updatedFiles = await Promise.all(
        files.map(async (file) => {
          if (file.type !== "document") return file;
          const pdfDoc = await PDFDocument.load(await file.file.arrayBuffer());
          return { ...file, pages: pdfDoc.getPageCount() };
        })
      );
      updateFiles(updatedFiles);
    })();
  }, []);

  const [loading, setLoading] = useState(false);

  // useEffect(() => {
  //   render();
  // });

  async function render() {
    setLoading(true);
    let [pdfbytes, pages] = await mergePdfs(
      files.map((file) => Array(file.count).fill(file)).flat()
    );
    // saveAs(
    //   new Blob([], {
    //     type: "application/pdf",
    //   }),
    //   "preview.pdf"
    // );
    if (name.length == 0) {
      toast.error("Name required", {
        position: "top-left",
      });
      setLoading(false);
      return;
    }

    var finalFile = await resizeToPageFormat(pdfbytes);
    var demoPDF = await firstPageDemo(finalFile);

    navigate("/preview", {
      state: {
        file: finalFile,
        demo: demoPDF,
        pages: pages,
        prevState: { files, b2b, colour, name },
      },
    });
  }
  console.log("colour", colour);
  console.log("b2b", b2b);
  console.log("name", name);
  return (
    <>
      <NavBar
        prev={() => navigate("/")}
        next={() => render()}
        loading={loading}
      />
      <div className="flex flex-wrap">
        <div className="">
          <NameInput setName={(value) => setName(value)} current={name} />
          <ImageSelector updatePos={console.log} />
          <PrintType setCol={(col) => setColour(col)} current={colour} />
          <B2B setb2b={() => setB2B((prev) => !prev)} current={b2b} />
        </div>
        <div className="flex-1 ml-4">
          <FileList
            files={files}
            deletor={deleteFile}
            countUpdator={updateCount}
          />
        </div>
        <ToastContainer />
      </div>
    </>
  );
}
