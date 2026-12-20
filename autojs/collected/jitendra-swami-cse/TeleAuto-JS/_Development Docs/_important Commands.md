node index.js account:add --name Jitu_72852 --phone 918949972852 --monitor --convert --broadcast
node index.js telegram:login <accountId>
node index.js source:add --channelId -1004324690702 --title For_ac_01 --accountId <accountId>
node index.js destination:add --channelId -1002052812178 --title Live_Desistup --accountId <accountId>
node index.js account:list
node index.js source:list
node index.js destination:list
node index.js
node index.js telegram:status bdb65feee65c1d84b20e541a
node index.js telegram:login bdb65feee65c1d84b20e541a

<!-- ---------------- Commands for databse ----------------- -->

mongosh
mongosh "mongodb://localhost:27017"
show dbs
use teleauto
show collections
db.messages.find().pretty()
db.conversionbatches.find().pretty()
db.links.find( {}, { normalizedUrl:1, conversionStatus:1, conversionBatchId:1 } )

May be the chat of @LinkConvertTeraAbot will help you to understand the behaviour of bot and that helps in designing parser
App send message as below -
6ab8e3e807dadea902981ce3 - https://terasharelink.com/s/1IZaBIh_u1Os8CdSlGC5_cg
6ab8e3e807dadea902981ce6 - https://terasharelink.com/s/1yA_3p3mUsGD_Zf7aUyY2hw
6ab8e3e807dadea902981ce9 - https://terasharelink.com/s/10h_jTDMX6lPq3X10cksUeg
6ab8e3e807dadea902981cec - https://terasharelink.com/s/1fLjg0ax3CgkCNPnD0qFYtg
6ab8e3e807dadea902981cef - https://terasharelink.com/s/1CjxxIEdlL0w5VIfiDWHD_w
6ab8e3e807dadea902981cf2 - https://terasharelink.com/s/1dqfEnDTL6-8DI3zUpR07Wg
6ab8e3e807dadea902981cf5 - https://terasharelink.com/s/10VcWpqX1MZvfBJhXPzFb3w
6ab8e46407dadea902981cfa - https://terasharelink.com/s/1q0YfN9NXgAkYhedf87hOlQ
6ab8e46407dadea902981cfd - https://terasharelink.com/s/1TEEObToVQeueY
6ab8f6ef70372b8628aa5461 - https://terasharelink.com/s/1uADfENuBu2bizoICrvyXLA
and bot replies with 2 messages as below:
first message is as below -
6ab8e3e807dadea902981ce3 - https://1024terabox.com/s/1Fxj6DyMX9Xk3bxEFXn_hdg
6ab8e3e807dadea902981ce6 - https://1024terabox.com/s/13gnmAXuL9gQJOuiWiSLEmw
6ab8e3e807dadea902981ce9 - https://1024terabox.com/s/1hd6Xp0CmOEiq7FOBKylJeA
6ab8e3e807dadea902981cec - https://1024terabox.com/s/1RseKwmJMTKHTCn6J-jtZRg
6ab8e3e807dadea902981cef - https://1024terabox.com/s/1wkwkyO1Lln_daG-Y6rokrg
6ab8e3e807dadea902981cf2 - https://1024terabox.com/s/1t_JmDzMigzz7_zAFunyNNQ
6ab8e3e807dadea902981cf5 - https://1024terabox.com/s/1RzjmxL-TWSa-VVvysjiQGQ
6ab8e46407dadea902981cfa - https://1024terabox.com/s/12LOQ_KuJY5uXTrcXSIiIIw
6ab8e46407dadea902981cfd -
6ab8f6ef70372b8628aa5461 - https://1024terabox.com/s/1KKaIKGY1oZdl1beg101ybA
and second message is as below -
https://terasharelink.com/s/1TEEObToVQeueY  System is busy, Please try again

Note if we chose a right template (store template in local file ) for sending batch of links then parsing will be easy.
The tempalate i think we should use will be as below -

```Javascript
`1. - ${LinkA_ID} - ${LinkA} |
2. - ${LinkB_ID} - ${LinkB} |
3. - ${LinkC_ID} - ${LinkC} |
4. - ${LinkD_ID} - ${LinkD} |
5. - ${LinkE_ID} - ${LinkE} |
6. - ${LinkF_ID} - ${LinkF} |
7. - ${LinkG_ID} - ${LinkG} |
8. - ${LinkH_ID} - ${LinkH} |
9. - ${LinkI_ID} - ${LinkI} |
10. - ${LinkJ_ID} - ${LinkJ} |`
```

For parsing first let's disscuss possible cases - (Suppose batch size is 4)
Case 1 - All Links get converted, most easy case ->
Sent Batch:

1. - LinkA_ID - LinkA |
2. - LinkB_ID - LinkB |
3. - LinkC_ID - LinkC |
4. - LinkD_ID - LinkD |

Reply:

1. - LinkA_ID - convertedLinkA |
2. - LinkB_ID - convertedLinkB |
3. - LinkC_ID - convertedLinkC |
4. - LinkD_ID - convertedLinkD |

Case 2 - Link C is Invalid to get converted ->
Sent Batch:

1. - LinkA_ID - LinkA |
2. - LinkB_ID - LinkB |
3. - LinkC_ID - LinkC |
4. - LinkD_ID - LinkD |

2 possible Replies first reply in which Link C just as it was in sent and second possible reply is in which link C is removed (with another message as system busy just don't care about second message):
first possible reply -

1. - LinkA_ID - convertedLinkA |
2. - LinkB_ID - convertedLinkB |
3. - LinkC_ID - LinkC |
4. - LinkD_ID - convertedLinkD |
     Second possible reply -
5. - LinkA_ID - convertedLinkA |
6. - LinkB_ID - convertedLinkB |
7. - LinkC_ID - |
8. - LinkD_ID - convertedLinkD |

Case 3 - All Links didn't get converted due to some server error or bot system error in that case what happens i don't know as it didn't happen yet may be there is no reply or may be there is an error message

<!-- ---------------------------------- -->

```text
I think bot listener and parser stil is not working. what i suggest you is be the experinced software engineer and think differently if it is not actually geting solved even after 2 times patching the code and give me working patch files if you need any type of suggestion or help i can do that
let me give you the message that teleauto send to bot is as -> 1. - 6abb7c1b96507a328e67d1dc - https://terasharelink.com/s/1uADfENuBu2bizoICrvyXLA |
2. - 6abb7c1b96507a328e67d1df - https://terasharelink.com/s/1IZaBIh_u1Os8CdSlGC5_cg |
3. - 6abb7c1b96507a328e67d1e2 - https://terasharelink.com/s/1yA_3p3mUsGD_Zf7aUyY2hw |
4. - 6abb7c1b96507a328e67d1e5 - https://terasharelink.com/s/10h_jTDMX6lPq3X10cksUeg |
5. - 6abb7c1b96507a328e67d1e8 - https://terasharelink.com/s/1fLjg0ax3CgkCNPnD0qFYtg |
6. - 6abb7c1b96507a328e67d1eb - https://terasharelink.com/s/1CjxxIEdlL0w5VIfiDWHD_w |
7. - 6abb7c1b96507a328e67d1ee - https://terasharelink.com/s/1dqfEnDTL6-8DI3zUpR07Wg |
8. - 6abb7c1b96507a328e67d1f1 - https://terasharelink.com/s/10VcWpqX1MZvfBJhXPzFb3w |
9. - 6abb7c1b96507a328e67d1f4 - https://terasharelink.com/s/1q0YfN9NXgAkYhedf87hOlQ |
10. - 6abb7c1b96507a328e67d1f7 - https://terasharelink.com/s/1TEEObToVQeueY |
And the bot replied is as ->
1. - 6abb7c1b96507a328e67d1dc - https://1024terabox.com/s/19c_8OcTmThZFErEWgGvyug |
2. - 6abb7c1b96507a328e67d1df - https://1024terabox.com/s/1pWVUxfWeFowuCmaTZG6GKw |
3. - 6abb7c1b96507a328e67d1e2 - https://1024terabox.com/s/1PupYPwhTB7Ogva1VSnz7XA |
4. - 6abb7c1b96507a328e67d1e5 - https://1024terabox.com/s/11Hyk3XUtxBnQezfO_vIfbA |
5. - 6abb7c1b96507a328e67d1e8 - https://1024terabox.com/s/1bRmbOfN9bLfGOkPn8Od5uw |
6. - 6abb7c1b96507a328e67d1eb - https://1024terabox.com/s/1lmvsXGrgEgmxVJ6oyJ7eNg |
7. - 6abb7c1b96507a328e67d1ee - https://1024terabox.com/s/1VDMmPuzwNzX3G-Li44VC6w |
8. - 6abb7c1b96507a328e67d1f1 - https://1024terabox.com/s/1DMmSyJMAZkmwfb4NtFhxSQ |
9. - 6abb7c1b96507a328e67d1f4 - https://1024terabox.com/s/1VIGIjKT3I_M_JTgcD6a47g |
10. - 6abb7c1b96507a328e67d1f7 -  |
and the teminal output after 5 minutes of bot replied is still as -> PS D:\JITU\Personnal Backup\Ideas and projects\TeleAuto JS\TeleAuto JS branch 2 Chat GPT> node .\index.js
Configuration Loaded
MongoDB Connected
TeleAuto Started
Monitoring Worker Started
[2026-09-29T14:20:57.778] [INFO] - [Running gramJS version 2.26.21]
[2026-09-29T14:20:57.792] [INFO] - [Connecting to 91.108.56.166:80/TCPFull...]
[2026-09-29T14:20:57.890] [INFO] - [Connection to 91.108.56.166:80/TCPFull complete!]
[2026-09-29T14:20:57.891] [INFO] - [Using LAYER 198 for initial connect]
Monitoring Account: Jitu_72852
Monitoring Source: For_ac_01
Batch Builder Worker Started
Converter Sender Worker Started
Converter Response Listener Worker Started
[2026-09-29T14:20:58.114] [INFO] - [Running gramJS version 2.26.21]
[2026-09-29T14:20:58.115] [INFO] - [Connecting to 91.108.56.130:80/TCPFull...]
[2026-09-29T14:20:58.209] [INFO] - [Connection to 91.108.56.130:80/TCPFull complete!]
[2026-09-29T14:20:58.209] [INFO] - [Using LAYER 198 for initial connect]
Message Received: For_ac_01
Links Captured: 10
Batch Created: 6abb7c2e96507a328e67d1fb (10 links)
[2026-09-29T14:21:58.162] [INFO] - [Running gramJS version 2.26.21]
[2026-09-29T14:21:58.163] [INFO] - [Connecting to 91.108.56.130:80/TCPFull...]
[2026-09-29T14:21:58.268] [INFO] - [Connection to 91.108.56.130:80/TCPFull complete!]
[2026-09-29T14:21:58.269] [INFO] - [Using LAYER 198 for initial connect]
Batch Sent To Converter: 6abb7c2e96507a328e67d1fb
Telegram Message ID: 37320

```
