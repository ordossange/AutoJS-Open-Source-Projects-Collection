import logo from "./assets/iicon.png";

import { useState, useEffect, useRef } from "react";

import useWebSocket, { ReadyState } from "react-use-websocket";

import { formatSeconds, formatTime, roundDown } from "./utils";

import { useLocation, useNavigate } from "react-router-dom";

import "./config";
const PAGE_PRINT_TIME = global.config.PAGE_PRINT_TIME;

function Cancel({ onClick }) {
  return (
    <button
      className="flex items-center justify-center h-7 text-lg  mt-5 bg-transparent text-red-600 hover:font-semibold focus:outline-none "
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

export default function Admin() {
  const navigate = useNavigate();
  const [tasks, setTasks] = useState([]);
  const wsProtocol = window.location.protocol === "https:" ? "wss:" : "ws:";
  const wsUrl = `${wsProtocol}//${window.location.host}/ws/admin`;
  const { sendJsonMessage, lastJsonMessage, readyState } = useWebSocket(wsUrl, {
    share: false,
    shouldReconnect: () => true,
  });

  useEffect(() => {
    if (!lastJsonMessage) return;
    console.log(`Got a new message: ${JSON.stringify(lastJsonMessage)}`);
    if ("error" in lastJsonMessage) {
      navigate("/error");
      return;
    }
    setTasks(lastJsonMessage);
  }, [lastJsonMessage]);
  const cancel = (id) => {
    sendJsonMessage({
      event: "cancel",
      id: id,
    });
  };
  return (
    <>
      <div className="bg-gray-800 p-4 flex items-center justify-between">
        <div className="flex items-center justify-center flex-1">
          <img src={logo} className="h-8 py-1" />
        </div>
        <div className="flex items-center space-x-4">
          <span className="text-white">{formatTime(0)}</span>
        </div>
      </div>
      <div className=" flex flex-col justify-start">
        <div>
          <div className="flex flex-col mt-10 space-y-4 text-center">
            {tasks.map((task, i) => {
              if (i == 0) {
                return (
                  <div className=" text-xl font-semibold  border-gray-500  ">
                    <span className="text-emerald-700 ">{`${i}) `}</span>
                    {`${task.name} · ${task.pages} pages · ${
                      formatSeconds(roundDown(task.pages * PAGE_PRINT_TIME)) ||
                      "1min"
                    } · ${formatTime(
                      roundDown(task.pagesBehind * PAGE_PRINT_TIME)
                    )}`}
                  </div>
                );
              } else {
                return (
                  <div>
                    <hr className=" bg-black" />
                    <div className="flex flex-row justify-between mx-5">
                      <div className="text-xl   decoration-gray-800 decoration-1 underline-offset-8">
                        <span className="text-amber-700 ">{`${i}) `}</span>
                        {`${task.name} · ${task.pages} pages · ${
                          formatSeconds(
                            roundDown(task.pages * PAGE_PRINT_TIME)
                          ) || "1min"
                        } · ${formatTime(
                          roundDown(task.pagesBehind * PAGE_PRINT_TIME)
                        )}`}
                      </div>
                      <Cancel onClick={() => cancel(task.id)} />
                    </div>
                  </div>
                );
              }
            })}
          </div>
        </div>
      </div>
    </>
  );
}
