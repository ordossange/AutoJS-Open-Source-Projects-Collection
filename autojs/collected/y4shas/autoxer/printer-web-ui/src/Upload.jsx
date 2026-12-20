import logo from "./assets/iicon.png";

import { useEffect } from "react";
import { useNavigate } from "react-router-dom";

import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

const MAX_SIZE_B = 104857600;

export default function Upload() {
  const navigate = useNavigate();
  const handleDrop = (event) => {
    event.preventDefault();
    const fileList = event.dataTransfer.files;
    handleFiles(fileList);
  };
  const handleDragOver = (event) => {
    event.preventDefault();
  };
  const handleChange = (event) => {
    handleFiles(event.target.files);
  };
  const handleFiles = (files) => {
    if (Array.from(files).some((file) => file.type !== "application/pdf")) {
      toast.error("Only pdf files are supported for now!", {
        position: "top-left",
      });
    } else if (
      Array.from(files)
        .map((file) => file.size)
        .reduce((a, b) => a + b) > MAX_SIZE_B
    ) {
      toast.error("Max 100Mb total", {
        position: "top-left",
      });
    } else {
      navigate("/edit", { state: { files: files, from: "/" } });
    }
  };

  useEffect(() => {
    window.addEventListener("drop", handleDrop);
    window.addEventListener("dragover", handleDragOver);
    return () => {
      window.removeEventListener("drop", handleDrop);
      window.removeEventListener("dragover", handleDragOver);
    };
  }, []);

  return (
    <>
      <div className="flex justify-center bg-[linear-gradient(180deg,_#485563_29%,_#29323c_100%)]">
        <img src={logo} className="h-10 py-2 absolute mt-1" />
        <div className="max-w-2xl h-full w-full px-3 ">
          <div className="flex flex-col items-center justify-center h-screen ">
            <p className="font-bold text-4xl pb-10  tracking-wide  text-transparent bg-clip-text  bg-[linear-gradient(60deg,_rgb(247,_149,_51),_rgb(243,_112,_85),_rgb(239,_78,_123),_rgb(161,_102,_171),_rgb(80,_115,_184),_rgb(16,_152,_173),_rgb(7,_179,_155),_rgb(111,_186,_130))]  ">
              Fast🚀 & Secure🔑
            </p>
            <div
              className="flex items-center my-2 py-1 px-4 text-sm text-gray-800 border border-gray-300 rounded-lg bg-gray-50 dark:bg-gray-800 dark:text-gray-300 dark:border-gray-600"
              role="alert"
            >
              <svg
                className="flex-shrink-0 inline w-4 h-4 me-3"
                aria-hidden="true"
                xmlns="http://www.w3.org/2000/svg"
                fill="currentColor"
                viewBox="0 0 20 20"
              >
                <path d="M10 .5a9.5 9.5 0 1 0 9.5 9.5A9.51 9.51 0 0 0 10 .5ZM9.5 4a1.5 1.5 0 1 1 0 3 1.5 1.5 0 0 1 0-3ZM12 15H8a1 1 0 0 1 0-2h1v-3H8a1 1 0 0 1 0-2h2a1 1 0 0 1 1 1v4h1a1 1 0 0 1 0 2Z" />
              </svg>
              <div>
                <span className="font-medium">Demo:</span> Only first page will be printed!
              </div>
            </div>
            <label
              htmlFor="dropzone-file"
              className="flex flex-col items-center justify-center w-full h-64 border-2 shadow-xl border-gray-900 border-dashed rounded-xl cursor-pointer bg-gray-50 hover:bg-gray-100 "
            >
              <div className="flex flex-col items-center justify-center pt-5 pb-6 ">
                <svg
                  className="w-10 h-10 mb-3 text-gray-400"
                  fill="none"
                  stroke="currentColor"
                  viewBox="0 0 24 24"
                  xmlns="http://www.w3.org/2000/svg"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth="2"
                    d="M7 16a4 4 0 01-.88-7.903A5 5 0 1115.9 6L16 6a5 5 0 011 9.9M15 13l-3-3m0 0l-3 3m3-3v12"
                  ></path>
                </svg>
                <p className="mb-2 text-sm text-slate-700 ">
                  <span className="font-semibold">Click to upload</span> or drag
                  and drop
                </p>
                <p className="text-xs text-slate-700">PDF (MAX. 100mb total)</p>
              </div>
              <input
                id="dropzone-file"
                type="file"
                className="hidden"
                multiple
                accept=".pdf"
                onChange={handleChange}
              />
            </label>
          </div>
        </div>
      </div>
      <ToastContainer />
    </>
  );
}
// .png,.jpg,.jpeg
