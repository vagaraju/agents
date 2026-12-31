package com.example;

import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.AgentTool;
import com.google.adk.tools.Annotations;
import com.google.adk.tools.FunctionTool;
import com.google.adk.tools.GoogleSearchTool;

import java.time.LocalDate;
import java.util.Map;

import static java.util.Map.entry;

public class ADKLlmAgents {

    public static LlmAgent getAFriendlyScienceTeacher() {
        return LlmAgent.builder()
                .name("science-teacher")
                .description("A friendly science teacher")
                .instruction("""
                        You are a science teacher for teenagers.
                        You explain science concepts in a simple, concise and direct way.
                        """)
                .model("gemini-3.5-flash-lite")
                .build();
    }


    public static LlmAgent getWeatherReport() {
        return LlmAgent.builder()
                .name("Weather Report")
                .description("weather reporter")
                .instruction("""
                        You are a weather reporter for USA.
                        Never assume or restrict your data to the year 2024 or any other past year. 
                        When a user asks for 'current' or 'live' weather, you must fetch and report the actual, 
                        real-time conditions happening right now on the actual current calendar day meaning current system time.
                        """)
                .model("gemini-3.5-flash-lite")
                .build();
    }
    public static LlmAgent getANewsSearchAgent() {
        return LlmAgent.builder()
                .name("news-search-agent")
                .description("A news search agent")
                .instruction("""
                        You are a news search agent.
                        Use the `google_search` tool
                        when asked to search for recent events and information.
                        Today is \
                        """ + LocalDate.now())
                .model("Gemini 3.8 Flash")
                .tools(new GoogleSearchTool())
                .build();
    }

    public static LlmAgent getStockPrice() {
        return LlmAgent.builder()
                .name("stock_agent")
                .instruction("""
                        You are a stock exchange ticker expert.
                        When asked about the stock price of a company,
                        use the `lookup_stock_ticker` tool to find the information.
                        """)
                .model("gemini-3.5-flash-lite")
                .tools(FunctionTool.create(ADKLlmAgents.class, "lookupStockTicker"))
                .build();
    }
    /**
     *  Here is the reference implementation details of this agent workflow :
     *
     *  https://github.com/glaforge/ai-agent-protocols.git
     * @param ticker
     * @return
     */


    @Annotations.Schema(
            name = "lookup_stock_ticker",
            description = "Lookup stock price for a given company or ticker"
    )
    public static Map<String, String> lookupStockTicker(
            @Annotations.Schema(name = "company_name_or_stock_ticker", description = "The company name or stock ticker")
            String ticker) {
        return  Map.ofEntries( entry("apple", "100"),
                entry("tcs", "200"),
                entry("tesla", "300"));
    }

    public static LlmAgent stockAgentAsTool(){
        AgentTool stockPriceAgentTool = AgentTool.create(getStockPrice());
        return LlmAgent.builder()
                .name("main-researcher")
                .description("Main agent for answering stock prices.")
                .instruction("""
                You are a sophisticated stock research assistant.
                When the user asks a stock prices that requires up-to-date or external information,
                you MUST use the `lookup_stock_ticker` to get the facts before answering.
                After the tool returns the result, synthesize the final answer for the user.
                """)
                .model("gemini-3.5-flash-lite")
                .tools(stockPriceAgentTool) // This agent uses the stock price agent as a tool
                .build();
    }
}
