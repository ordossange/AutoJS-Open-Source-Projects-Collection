-- CLIENT-SIDE XP / LEVEL SYSTEM (Executor Safe)
-- INSTANT +400 LEVELS

local player = game.Players.LocalPlayer
local PlayerGui = player:WaitForChild("PlayerGui")

--================ CONFIG ================
local XP_PER_LEVEL = 100
local XP_GAIN = 25
local STARTING_LEVEL_BOOST = 400
--======================================

local Level = 1 + STARTING_LEVEL_BOOST
local XP = 0

--================ GUI ===================
local gui = Instance.new("ScreenGui")
gui.Name = "ClientXP"
gui.Parent = PlayerGui

local frame = Instance.new("Frame", gui)
frame.Size = UDim2.fromScale(0.3, 0.15)
frame.Position = UDim2.fromScale(0.35, 0.8)
frame.BackgroundColor3 = Color3.fromRGB(25, 25, 25)
frame.BorderSizePixel = 0
frame.Active = true
frame.Draggable = true

Instance.new("UICorner", frame).CornerRadius = UDim.new(0, 16)

local title = Instance.new("TextLabel", frame)
title.Size = UDim2.fromScale(1, 0.3)
title.BackgroundTransparency = 1
title.TextScaled = true
title.TextColor3 = Color3.new(1,1,1)

local barBG = Instance.new("Frame", frame)
barBG.Size = UDim2.fromScale(0.9, 0.2)
barBG.Position = UDim2.fromScale(0.05, 0.4)
barBG.BackgroundColor3 = Color3.fromRGB(50,50,50)
barBG.BorderSizePixel = 0

Instance.new("UICorner", barBG).CornerRadius = UDim.new(0, 12)

local bar = Instance.new("Frame", barBG)
bar.Size = UDim2.fromScale(0, 1)
bar.BackgroundColor3 = Color3.fromRGB(255, 80, 80)
bar.BorderSizePixel = 0

Instance.new("UICorner", bar).CornerRadius = UDim.new(0, 12)

local button = Instance.new("TextButton", frame)
button.Size = UDim2.fromScale(0.6, 0.25)
button.Position = UDim2.fromScale(0.2, 0.7)
button.Text = "+ XP"
button.TextScaled = true
button.BackgroundColor3 = Color3.fromRGB(200, 60, 60)
button.TextColor3 = Color3.new(1,1,1)

Instance.new("UICorner", button).CornerRadius = UDim.new(0, 12)

--================ LOGIC =================
local function updateUI()
	title.Text = "LEVEL " .. Level
	bar.Size = UDim2.fromScale(XP / XP_PER_LEVEL, 1)
end

button.MouseButton1Click:Connect(function()
	XP += XP_GAIN
	if XP >= XP_PER_LEVEL then
		XP -= XP_PER_LEVEL
		Level += 1
	end
	updateUI()
end)

-- Initial update (shows +400 levels instantly)
updateUI()
