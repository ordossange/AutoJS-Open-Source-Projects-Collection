import Message from "../models/MessageModel.js";

export const MessageRepository = {
  create(data){
    return Message.create(data);
  }
};