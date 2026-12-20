import logo from "./assets/iicon.png";

import { useLocation, useNavigate } from "react-router-dom";

import { useState } from "react";

import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

function FileList({ files, colour }) {
  return (
    <>
      <div className="mt-4 pb-3 flex max-h-[400px] w-full flex-col overflow-y-scroll  no-scrollbar">
        {files.map((file) => {
          return (
            <div className="grid-cols-4 group flex items-center gap-x-5 rounded-md py-2  transition-all duration-75 ">
              <div className="flex h-12 w-12 items-center rounded-lg bg-gray-200 text-black ">
                <span className="tag w-full text-center text-lg font-medium text-slate-700 px-2 ">
                  {file.ftype.split("/")[1].toUpperCase()}
                </span>
              </div>

              <div className="flex flex-col  justify-between font-semibold text-slate-100 ">
                <div className="mr-auto ">
                  <p className="text-[15px] w-[70px] lg:w-[100px] truncate">
                    {file.name}
                  </p>
                  <span className="text-sm font-light text-gray-400">
                    {file.pages
                      ? file.pages != 1
                        ? `${file.pages} pages`
                        : `${file.pages} page`
                      : "..."}
                  </span>
                </div>
              </div>
              <div className="ml-auto lg:pr-10 font-thin text-slate-400">
                <div className="text-lg">
                  {file.count} {file.count == 1 ? "copy" : "copies"}
                </div>
              </div>
              <div className="ml-auto lg:pr-10 font-medium text-slate-100">
                <div className="text-lg">
                  ₹{file.pages * (colour ? 10 : 3) * file.count}
                </div>
              </div>
            </div>
          );
        })}
      </div>
    </>
  );
}

export default function Checkout() {
  const location = useLocation();
  const navigate = useNavigate();

  const [state, _] = useState(location.state);
  const [loading, setLoading] = useState(false);
  const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

  const upload = async () => {
    setLoading(true);
    await sleep(1000);
    try {
      let r = await fetch(
        `/upload?pages=${state.pages}&name=${state.name}&colour=${state.colour}&b2b=${state.b2b}`,
        {
          method: "POST",
          body: state.demo,
        }
      );
      if (r.status != 200) {
        return navigate("/error");
      }
      let data = await r.json();
      if (data.id) {
        navigate("/status", { state: { id: data.id, prevState: state } });
      } else {
        return navigate("/error");
      }
    } catch (err) {
      console.error(err);
      setLoading(false);
      toast.error("Check your internet connection", {
        position: "top-left",
      });
    }
  };

  return (
    <>
      <div className="h-screen">
        <div className="flex flex-wrap h-full">
          <div
            className={
              "w-full md:w-1/2  min-h-1/2 md:h-full px-5 " +
              (state.colour ? "bg-gradient-to-r from-blue-700 to-purple-900" : "bg-black")
            }
          >
            <div className="">
              <img
                src={logo}
                className="h-10 py-2 absolute mt-3 lg:mt-4 ml-[25vw] lg:ml-[18vw]"
              />
            </div>

            <div className="text-slate-50 lg:mt-32 lg:ml-32 mt-10 ml-5 text-lg font-thin pt-2">
              Pay
            </div>
            <div className="flex flex-row">
              <div className="text-slate-50  pt-2 lg:ml-32  ml-5 text-4xl font-bold">
                ₹ {state.pages * (state.colour ? 10 : 3)}
              </div>
              <div className="text-gray-400 font-thin pt-6 pl-1">
                ({state.pages} {state.pages == 1 ? "page" : "pages"})
              </div>
            </div>
            <div className="pt-2 lg:ml-32  ml-5 mr-10">
              <FileList files={state.files} colour={state.colour} />
            </div>
          </div>
          <div className="w-full md:w-1/2 bg-white h-1/2 md:h-full px-5 pr-8 lg:pt-32 pt-10">
            <div className="pt-2 lg:ml-32  ml-5 text-xl font-semibold underline decoration-1 underline-offset-2">
              Price Breakup
            </div>

            <div className="flex flex-row justify-between  lg:ml-32 mt-3 ml-5 max-w-80 ">
              <div>
                <div className="text-lg font-light">
                  {state.colour ? "Colour" : "B/W"}
                </div>
                <div className="text-gray-700 text-xs font-thin">
                  ({state.colour ? "10₹/page" : "3₹/page"})
                </div>
              </div>
              <div className="font-bold">
                ₹{state.pages * (state.colour ? 10 : 3)}
              </div>
            </div>
            <div className="flex flex-row justify-between  lg:ml-32 mt-3 ml-5 max-w-80">
              <div>
                <div className="text-lg font-light">Taxes</div>
                <div className="text-gray-700 text-xs font-thin">(18%)</div>
              </div>
              <div className="font-bold">₹0</div>
            </div>
            <div className="max-w-80 mr-3">
              <hr className="w-full lg:ml-32 mt-3 ml-5 border-black" />
              <button
                type="button"
                onClick={upload}
                className="flex lg:ml-32 mt-3 justify-center ml-5 w-full  text-white bg-[#050708] hover:bg-[#050708]/80  font-medium rounded-lg text-sm px-5 py-2.5 text-center "
              >
                {!loading ? (
                  `Pay ₹${state.pages * (state.colour ? 10 : 3)}`
                ) : (
                  <div className="justify-center">
                    <svg
                      aria-hidden="true"
                      className="w-6 h-6 text-gray-400 animate-spin dark:text-gray-600 fill-white"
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
              </button>
            </div>
          </div>
        </div>
        <ToastContainer />
      </div>
    </>
  );
}
