import { useState } from "react";
import "./array.css";

export default function ImageArray({ updatePos }) {
  const [nodeHover, setNodeHover] = useState([0, 0]);
  const [currentNode, setCurrentNode] = useState([0, 0]);

  return (
    <div>
      {Array(3)
        .fill(Array(2).fill(0))
        .map((e, i) => (
          <div className="flex flex-row rounded-">
            {e.map((e2, i2) => (
              <div
                className={
                  "w-10 h-10 border-4 rounded-lg  " +
                  (currentNode[0] >= i && currentNode[1] >= i2
                    ? "border-blue-600 border-4 "
                    : "") +
                  (nodeHover[0] >= i && nodeHover[1] >= i2
                    ? "border-blue-600 border-4"
                    : "")
                }
                onMouseOver={() => setNodeHover([i, i2])}
                onClick={() => {
                  updatePos([i, i2]);
                  setCurrentNode([i, i2]);
                }}
              >
                {" "}
              </div>
            ))}
          </div>
        ))}
    </div>
  );
}
