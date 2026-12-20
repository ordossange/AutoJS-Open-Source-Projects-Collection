-- Headless check of the nvim-dap example of the "调试脚本" guide (3-Probe Debugger P7.3, T27); driven by check_p73_examples.py.
-- Arguments: <dap dir> <local file> <breakpoint line> <port> <local root> <remote root> <ready file> <result file>.
-- It attaches with the documented configuration, waits for the stop at the breakpoint, reads the frame and the
-- variable `b`, continues and writes one JSON object (no evaluated text beyond the value of `b`).
local dap_dir, file, line, port, local_root, remote_root, ready_file, result_file = unpack(arg)
vim.opt.rtp:prepend(dap_dir)
local dap = require("dap")

local result = { attached = false, stopped = false }
local function write(path, text)
  local f = assert(io.open(path, "w"))
  f:write(text)
  f:close()
end

-- The configuration as the guide writes it (adapter "server" on the forwarded port).
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = tonumber(port) }
dap.configurations.javascript = {
  {
    type = "autojs6",
    request = "attach",
    name = "AutoJs6: attach",
    waitForTarget = true,
    localRoot = local_root,
    remoteRoot = remote_root,
  },
}

vim.cmd("edit " .. vim.fn.fnameescape(file))
vim.api.nvim_win_set_cursor(0, { tonumber(line), 0 })
dap.toggle_breakpoint()

local stopped_body, ended = nil, false
dap.listeners.after.event_initialized["p73"] = function()
  result.attached = true
end
dap.listeners.after.event_stopped["p73"] = function(_, body)
  stopped_body = body
end
dap.listeners.after.event_terminated["p73"] = function()
  ended = true
end
dap.listeners.after.event_exited["p73"] = function()
  ended = true
end
dap.listeners.after.event_output["p73"] = function(_, body)
  if body and body.output and body.output:find("pairingKey", 1, true) then
    result.pairing_key_line = true
  end
end

dap.run(dap.configurations.javascript[1])
-- The attach waits for the next script; tell the driver to start it.
vim.wait(15000, function() return dap.session() ~= nil end, 50)
write(ready_file, "ready")

result.stopped = vim.wait(90000, function() return stopped_body ~= nil end, 50)
local session = dap.session()
if result.stopped and session then
  result.reason = stopped_body.reason
  local frames, scopes, variables
  session:request("stackTrace", { threadId = stopped_body.threadId }, function(err, resp)
    frames = err and {} or resp.stackFrames
  end)
  vim.wait(10000, function() return frames ~= nil end, 20)
  local top = frames and frames[1]
  if top then
    result.line = top.line
    result.source = top.source and (top.source.name or top.source.path)
    result.local_path = top.source and top.source.path
    session:request("scopes", { frameId = top.id }, function(err, resp)
      scopes = err and {} or resp.scopes
    end)
    vim.wait(10000, function() return scopes ~= nil end, 20)
    if scopes and scopes[1] then
      session:request("variables", { variablesReference = scopes[1].variablesReference }, function(err, resp)
        variables = err and {} or resp.variables
      end)
      vim.wait(10000, function() return variables ~= nil end, 20)
      for _, v in ipairs(variables or {}) do
        if v.name == "b" then result.b = v.value end
      end
      result.variables = #(variables or {})
    end
  end
  dap.continue()
  result.ended = vim.wait(30000, function() return ended or dap.session() == nil end, 50)
end
pcall(dap.terminate)
vim.wait(2000, function() return dap.session() == nil end, 50)
write(result_file, vim.json.encode(result))
vim.cmd("qa!")
