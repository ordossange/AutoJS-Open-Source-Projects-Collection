import logo from "./assets/iicon.png";
import checkmark from "./assets/checkmark.svg";
import cross from "./assets/cross.svg";
import question from "./assets/question.svg";

import { useState, useEffect, useRef } from "react";
import { useLocation } from "react-router-dom";
import useWebSocket, { ReadyState } from "react-use-websocket";

import { ToastContainer, toast } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

import { formatSeconds, formatTime, roundDown } from "./utils";

import "./config";
const PAGE_PRINT_TIME = global.config.PAGE_PRINT_TIME;

const MESSAGES = {
  // add random
  queued: "Please wait while we print your files",
  printing: "Your document is being printed woohoo",
  completed: "Thanks for printing",
  error_invalid_id: "Your print was not found.",
  cancel_success:
    "Your print was canceled successfully,\n you will be receiving a full refund!",
  print_error: "Your print failed,\n you will be receiving a full refund!",
};

function Cancel({ onClick, status }) {
  return (
    <button
      className={
        "flex items-center justify-center h-7 text-lg  mt-5 bg-transparent text-red-600 hover:font-semibold focus:outline-none " +
        (status != "queued" ? "hidden" : "")
      }
      onClick={onClick}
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
      Cancel
    </button>
  );
}

function DisplayPosition({ position, state, pagesBehind }) {
  return (
    <div className="w-72 h-96 bg-slate-500 rounded-lg justify-between flex flex-col">
      <span className="text-white text-sm mt-3 font-light">
        {state.pages} pages ·
        {" " + formatSeconds(state.pages * PAGE_PRINT_TIME)}
      </span>
      <div className="flex flex-col items-center justify-center ">
        <span className="text-white text-xl mt-2">
          There {position == 1 ? "is" : "are"}
        </span>
        <span className="text-white text-9xl font-bold">{position}</span>
        <span className="text-white text-xl mt-2">
          {position == 1 ? "person" : "people"} ahead of you.
        </span>
      </div>
      <div
        className={
          "my-4 flex flex-row justify-between px-20 truncate " +
          (pagesBehind ? "" : "invisible")
        }
      >
        <div className="text-white font-medium ">EWT</div>
        <div className="text-white font-light pl-2">
          {(formatSeconds(roundDown(pagesBehind * PAGE_PRINT_TIME)) ||
            "1min  ") +
            " · " +
            formatTime(roundDown(pagesBehind * PAGE_PRINT_TIME))}
        </div>
      </div>
    </div>
  );
}

export default function Status() {
  const location = useLocation();
  const state = location.state.prevState;

  const [status, updateStatus] = useState("queued");
  const [position, setPosition] = useState("...");
  const [pagesBehind, setPagesBehind] = useState(null);
  const reconnect = useRef(false);
  const wsProtocol = window.location.protocol === "https:" ? "wss:" : "ws:";
  const wsUrl = `${wsProtocol}//${window.location.host}/ws`;
  const { sendJsonMessage, lastJsonMessage, readyState } = useWebSocket(wsUrl, {
    share: false,
    shouldReconnect: () => reconnect.current,
  });

  useEffect(() => {
    console.log("Connection state changed");
    if (readyState === ReadyState.OPEN) {
      if (location.state.id) {
        sendJsonMessage({
          id: location.state.id,
          event: "subscribe",
        });
      }
    }
  }, [readyState]);

  useEffect(() => {
    if (!lastJsonMessage) return;
    console.log(`Got a new message: ${JSON.stringify(lastJsonMessage)}`);
    setPosition(lastJsonMessage.position);
    if ("position" in lastJsonMessage) {
      setPosition(lastJsonMessage.position);
    }
    if (lastJsonMessage.status) {
      if ("cancel_error" == lastJsonMessage.status) {
        toast.error("An error occurred while canceling your print...", {
          position: "top-left",
        });
        return;
      }
      updateStatus(lastJsonMessage.status);
    }
    if ("pagesRear" in lastJsonMessage) {
      setPagesBehind(lastJsonMessage.pagesRear);
    }
  }, [lastJsonMessage]);

  // useEffect(() => {
  //   window.history.pushState(null, document.title, window.location.href);
  //   window.addEventListener("popstate", function (event) {
  //     window.history.pushState(null, document.title, window.location.href);
  //   });
  // }, []);

  const renderStatusComponent = () => {
    switch (status) {
      case "cancel_success":
      case "completed":
        return (
          <div className="w-72 h-96 bg-slate-500 rounded-lg justify-between flex flex-col">
            <img src={checkmark} className="pt-5" />
          </div>
        );
      case "error":
      case "print_error":
      case "error_invalid_id":
        return (
          <div className="w-72 h-96 bg-slate-500 rounded-lg justify-between flex flex-col">
            <img src={cross} className="pt-5 m-10" />
          </div>
        );

      case "queued":
      case "printing":
        return (
          <DisplayPosition
            state={state}
            pagesBehind={pagesBehind}
            position={position}
          />
        );
      default:
        return (
          <div className="w-72 h-96 bg-slate-500 rounded-lg justify-between flex flex-col">
            <img src={question} className="pt-5 m-10" />
          </div>
        );
    }
  };

  const cancelPrint = () => {
    if (!window.confirm("Are you sure you want cancel the print?")) {
      return;
    }
    if (position == 0) {
      toast.error("Cannot cancel print while printing", {
        position: "top-left",
      });
    } else {
      sendJsonMessage({ event: "cancel", id: location.state.id });
    }
  };
  return (
    <>
      <div className=" bg-gradient-to-r from-slate-500 to-slate-700 py-3 text-slate-50  flex justify-center">
        <img src={logo} className="h-10 py-2  " />
      </div>

      <div className="py-8 text-center bg-neutral-900 h-screen">
        <div className="text-white pb-3">
          <div className="text-3xl font-semibold">Hi, {state.name}</div>
          <div>{MESSAGES[status]}</div>
        </div>
        <div className="flex flex-col items-center ">
          {renderStatusComponent()}
          <Cancel onClick={cancelPrint} status={status} />
        </div>
      </div>
      <ToastContainer />
    </>
  );
}
