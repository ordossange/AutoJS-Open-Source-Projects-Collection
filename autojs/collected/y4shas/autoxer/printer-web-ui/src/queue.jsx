import logo from "./assets/iicon.png";

import { useState, useEffect, useRef } from "react";

import useWebSocket, { ReadyState } from "react-use-websocket";

import { formatSeconds, formatTime, roundDown } from "./utils";
import Draggable from "react-draggable";
import "./config";
const PAGE_PRINT_TIME = global.config.PAGE_PRINT_TIME;

export default function Management() {
  const [tasks, setTasks] = useState([]);
  const [publicURL, setURL] = useState(null);
  const wsProtocol = window.location.protocol === "https:" ? "wss:" : "ws:";
  const wsUrl = `${wsProtocol}//${window.location.host}/ws/display`;
  const { sendJsonMessage, lastJsonMessage, readyState } = useWebSocket(wsUrl, {
    share: false,
    shouldReconnect: () => true,
  });

  useEffect(() => {
    if (!lastJsonMessage) return;
    console.log(`Got a new message: ${JSON.stringify(lastJsonMessage)}`);
    setTasks(lastJsonMessage);
  }, [lastJsonMessage]);
  useEffect(() => {
    (async () => {
      let r = await fetch("/scan");
      setURL(await r.text());
    })();
  }, []);

  return (
    <>
      <div className="bg-gray-800 p-4 flex items-center justify-between">
        <div className="flex items-center justify-center flex-1">
          <img src={logo} className="h-8 py-1" />
        </div>
        <div className="flex items-center space-x-4">
          <span className="text-white text-lg mr-1">{formatTime(0)}</span>
        </div>
      </div>
      <div className=" flex flex-col justify-start">
        <Draggable axis="x">
          <div className="text-3xl mt-10 font-bold">
            {tasks.length ? "Now printing," : "No tasks in queue."}
          </div>
        </Draggable>

        <div>
          <div className="flex flex-col mt-10 space-y-4 text-center">
            {tasks.map((task, i) => {
              if (i == 0) {
                return (
                  <div className=" text-4xl font-semibold  border-gray-500 pb-4">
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
                  <div className="text-xl overline  decoration-gray-800 decoration-1 underline-offset-8">
                    <span className="text-amber-700 ">{`${i}) `}</span>
                    {`${task.name} · ${task.pages} pages · ${
                      formatSeconds(roundDown(task.pages * PAGE_PRINT_TIME)) ||
                      "1min"
                    } · ${formatTime(
                      roundDown(task.pagesBehind * PAGE_PRINT_TIME)
                    )}`}
                  </div>
                );
              }
            })}
          </div>
        </div>
      </div>
      <Draggable axis="x">
        <div className="bottom-0 right-0 absolute text-center  ">
          <span className="text-lg">Scan me</span>
          <img
            src="/scan/qr"
            alt="QR Code"
            className="object-scale-down h-48 w-96 ml-5"
          />
          <span>or visit</span>
          <pre className="text-lg mb-2">{publicURL}</pre>
        </div>
      </Draggable>
    </>
  );
}
