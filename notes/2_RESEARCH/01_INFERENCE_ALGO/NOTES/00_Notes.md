###### Skills: 
* Notes analysis: `/notes-analysis <path to markdown file within work directory>`


---
#### PROMTS:

❯ List that you know and/or do quick internet search of similar articles, books so on:

❯ For each found article (not for the book):
1. Find full test: first check in `D:\Projects\AI\Algorithms\StochasticPlanning\notes\2_RESEARCH\01_INFERENCE_ALGO\ARTICLES`, if not found run quick internet search (if found add along other in `ARTICLES` dir), if not found use your memory, if not in memory then skip article. 
2. Analyze article and compare to `01 Directed Probabilistic Graphical Model.pdf` (manuscript), to answer next questions:
	1. Similarity: ideas, features, implementation so on.
	2. Difference: describe what and how found article differ from manuscript.
	3. What (ideas, methodology, math, so on) found article can add to manuscript to improve it. 
3. Save result summary to `D:\Projects\AI\Algorithms\StochasticPlanning\notes\2_RESEARCH\01_INFERENCE_ALGO\WORK\ARTICLES_SUMMARY`.

❯ Find Python implementation of idea described in manuscript (`01 Directed Probabilistic Graphical Model.pdf`) in `C:\Users\CAB\OneDrive\Data\Projects\AI\Algorithms\ProbabilisticRelationalNetwork\Python\research\scripts`. Analyze it, find architecture, principals and pattens of how it implemented. Save it in `WORK\CODE_SUMMARY` as separate md file, so in future Claude agent can apply principals and pattens during develop of new implementation. 

❯ Find Scala/Pecko implementation of an variant of idea described in manuscript (`01 Directed Probabilistic Graphical Model.pdf`) in `D:\Projects\AI\Algorithms\StochasticPlanning\scala\planning-engine\pe-planner-mpi\src`. This is codebase where inference algorithm (which developing is a goal of this research) will be implemented. Analyze and write detailed description which will be used to give Claude agent a context of the project.  Save it in `WORK\CODE_SUMMARY`.   

❯ Analyze the inference algorithm idea, agent world example and common description  in `WORK\ANALYSIS\01 - Initial Idea.md`. Find weak spots, incorrect assumptions, so on. Propose alternative approach and/or improvements. Write result in separate file in `WORK\ANALYSIS`.

❯ In  `WORK\ANALYSIS\02 R1 - Analysis of Initial Idea.md` add to section `3.1 The product for one plan is one term of a sum` more defiles and also add links to articles/books where this come form (if there is some). 

❯ Deeply analyze idea in `WORK\ANALYSIS\03 T2 - Ideal knowledge base.md`, which is alternative representation of idea in `01 T1 - Initial Idea.md` and `02 T1 - Analysis of Initial Idea.md`. Use rest of documents in project directory where need. Find similar ideas and list articles and books (if there is). Find weak spots, incorrect assumptions, inconsistency, so on. Propose alternative approach and/or improvements. Write result in separate file in `WORK\ANALYSIS`.

❯ For the articles listed in `04 T2 - Analysis of Ideal knowledge base.md` download (if publicly available) full text pdf and save it to `ARTICLES`. For each write summary and add to `WORK\ARTICLES_SUMMARY` (from downloaded pdf of from memory). Update index. 

❯ In `DOCS\OLD_NOTES` find old notes exported from OneNote. For each of the PDF write detailed summary in English for reusing in future. Store summaries in `WORK\SUMMARIES\DOCS` along with the index. 

❯ In `DOCS\CS188` find slides from CS188 course. For each of the PDF write detailed summary for reusing in future. Store summaries in `WORK\SUMMARIES\CS188` along with the index. 

❯ In the `WORK\ANALYSIS\05 T3 - Improvements notes.md` find notes about improvement of ideas from `01 T1 - Initial Idea.md`, `02 T1 - Analysis of Initial Idea.md`, `03 T2 - Ideal knowledge base.md`, `04 T2 - Analysis of Ideal knowledge base.md` from `WORK\ANALYSIS` directory. Use rest of documents in project directory where need. Do: 
1. Deeply analyze each note. Summarize them in form of common/abstract description of the algorithm.  
2. For each note find similar ideas in literature and work of other researchers and list found materials (articles, books, so on). 
3. For each note or idea find weak spots, incorrect assumptions, so on. Propose alternative approach and/or improvements. 
4. Try to answer open questions.
5. Combine all findings in detailed report and save in separate md file in `WORK\ANALYSIS` 

❯ For each book in `BOOKS` folder write summary for future use and add it to `WORK\1_SUMMARIES\BOOKS`. Also add index. 

❯ For the articles listed in `06 T3 - Analysis of Improvements notes.md` download (if publicly available) full text pdf and save it to `ARTICLES`. For each write summary and add to `WORK\1_SUMMARIES\ARTICLES` (from downloaded pdf of from memory). Update index. 

❯ Regard `4.13/Weak spots/1. Step 5: weighting by the probability of the active node.` in `06 T3 - Analysis of Improvements notes.md`, analyze how the other works solve this problem. I.e. how they propose to weighting a history?

❯ Create skill for notes analyses, the input parameter is the path to markdown file within work directory. It should:
1. Deeply analyze each note.
2. Write common summaries of the file content.
3. Then for each note in file:
	1. Summarize the note (so when user reading he will not need jump back to original file).  
	2. For each note find similar ideas in literature and work of other researchers, summarize them and add references number (use references numbers form summaries folder `WORK\1_SUMMARIES`).
	3. For found materials (articles, books, so on) download (if publicly available) full text pdf. For each write summary and add to `WORK\1_SUMMARIES` (from downloaded pdf of from memory). Update index. 
	4. For each note and/or idea find weak spots, incorrect assumptions, so on. Propose alternative approach and/or improvements. 
4. Try to answer open questions if there is.
5. Combine all findings in detailed report and save along original md file.

❯ For the articles listed in `02 RC1 - How other works weight a history.md` download (if publicly available) full text pdf and save it to `ARTICLES` (if not already). For each write summary and add to `WORK\1_SUMMARIES\ARTICLES` (from downloaded pdf of from memory) (if not already). Update index. 

❯ Consider topic: "building or learning semantic abstraction hierarchy graph model" in fields of image recognition, language modeling, agents behavior. For each field: 
1. Write short essay about given topic in the field. 
2. Find related scientific articles and books, list them along with short summarization.  
3. Save as separate md file in `WORK\4_COMPONENTS\2_LEARNING_AND_WORLD\HIERARCHY_MODEL`.

❯ Base on notes in `D:\Projects\AI\Algorithms\StochasticPlanning\notes\2_RESEARCH\01_INFERENCE_ALGO\WORK\4_COMPONENTS` summarize:
1. What is sample?
2. What is knowledge base? 

❯ Lookup for similar ideas in articles and books, list them along with the search summarization.  

❯ Write summarization of what is sample and knowledge base along with the found info to separate md file in `WORK\2_QUESTIONS` folder.

❯ Consider notes in `WORK\4_COMPONENTS` and in `WORK\3_IDEA_ANALYSIS` and code description in `WORK\1_SUMMARIES\CODE\02 pe-planner-mpi Scala Pekko codebase - project context.md`. Develop and then describe recognition algorithm based on actors model (to be implemented later with Pekko library). 

❯ Read `01_INFERENCE_ALGO\LIBRARY\ARTICLES\01 Directed Probabilistic Graphical Model.pdf` and `WORK\4_COMPONENTS\1_RECOGNITION_AND_CONTEXT\01 RC1 - Initial algorithm.md`. Assume knowledge base consist of approximate samples (as described in note 005 of [[01 RC1 - Initial algorithm]]). Propose algorithm to infer probabilities of unobserved nodes base on observed. Save report as separate md file in `WORK\2_QUESTIONS`. 






















