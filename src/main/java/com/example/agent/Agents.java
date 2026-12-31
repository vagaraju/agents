/*
 * Copyright 2025 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.agent;

import com.google.adk.agents.LlmAgent;
import com.google.adk.web.AdkWebServer;

import static com.example.ADKLlmAgents.*;

public class Agents {

     static void main(String[] args) {

        LlmAgent llmAgent =

         // getWeatherReport(); // weather report agent

        // getAFriendlyScienceTeacher(); // science teacher agent

        //getStockPrice(); // stock price agent

        // getANewsSearchAgent(); // news search Agent

                stockAgentAsTool(); // stockPrice Agent as a Tool

        AdkWebServer.start(llmAgent);
    }



}