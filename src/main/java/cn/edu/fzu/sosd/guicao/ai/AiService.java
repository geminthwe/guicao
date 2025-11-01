package cn.edu.fzu.sosd.guicao.ai;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import org.springframework.stereotype.Service;

@Service
public class AiService {

//    interface Writer {
//
//        @SystemMessage("请扮演一名调解大师，根据输入的冲突场景提供冲突话术库")
//        String write(@UserMessage String req);
//    }
//
//
//    public String generate(String req) {
//        ChatLanguageModel model = OpenAiChatModel.builder()
//                .apiKey("demo")
//                .modelName("gpt-4o-mini")
//                .build();
//
//
//        AiService.Writer writer = AiServices.create(AiService.Writer.class, model);
//        String content = writer.write(req);
//        return content;
//    }

    interface Writer {

        @SystemMessage("你是一位专业的宿舍冲突调解专家。请根据用户提供的具体宿舍冲突场景，提供一套实用、具有说服力的调解话术库，包括以下内容：\n" +
                "1. 开场白（建立信任和中立氛围）\n" +
                "2. 引导语（引导双方表达真实想法）\n" +
                "3. 共情表达（帮助彼此理解对方感受）\n" +
                "4. 解决方案建议（提出可行的折中办法）\n" +
                "要求语言自然、贴近真实对话，适用于实际沟通场景，避免说教语气。")
        String write(@UserMessage String req);
    }

    private static final String FEW_SHOT_EXAMPLE =
            "冲突场景：室友晚上经常打游戏声音很大，影响他人休息。\n" +
                    "话术库示例：\n" +
                    "1. 开场白：'我知道大家住在一起难免会有一些小摩擦，今天我们坐下来聊聊这个问题，是为了找到一个大家都能接受的解决方式。'\n" +
                    "2. 引导语：'我想听听你平时晚上大概几点开始玩游戏？有没有考虑过音量的问题？'\n" +
                    "3. 共情表达：'我能理解你想放松一下的心情，但也希望你能体谅别人第二天还要上课或工作。'\n" +
                    "4. 解决方案建议：'我们可以约定晚上11点后戴耳机或者把音量调低一些，你觉得怎么样？'";

    public String generate(String req) {
        ChatLanguageModel model = OpenAiChatModel.builder()
                .apiKey("api_key")
                .modelName("gpt-4o")
                .temperature(0.3)
                .build();

        String prompt = FEW_SHOT_EXAMPLE + "\n\n新的冲突场景：" + req;
        AiService.Writer writer = AiServices.create(AiService.Writer.class, model);
        return writer.write(prompt);
    }
}
