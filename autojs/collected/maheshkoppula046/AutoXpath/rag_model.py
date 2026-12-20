

from langchain_community.document_loaders import TextLoader
from langchain_text_splitters import RecursiveCharacterTextSplitter
from langchain_community.vectorstores import FAISS
from langchain_community.embeddings import HuggingFaceEmbeddings
from langchain_groq import ChatGroq
import os
def build_dom_index(file_path):

    loader = TextLoader(file_path, encoding="utf-8")
    docs = loader.load()

    splitter = RecursiveCharacterTextSplitter(
        chunk_size=800,
        chunk_overlap=150
    )

    chunks = splitter.split_documents(docs)

    embeddings = HuggingFaceEmbeddings(
        model_name="sentence-transformers/all-MiniLM-L6-v2"
    )

    vector_db = FAISS.from_documents(chunks, embeddings)

    vector_db.save_local("dom_index")

    print("DOM index created")



def retrieve_dom_context(query):

    embeddings = HuggingFaceEmbeddings(
        model_name="sentence-transformers/all-MiniLM-L6-v2"
    )

    db = FAISS.load_local("dom_index", embeddings, allow_dangerous_deserialization=True)

    results = db.similarity_search(query, k=5)

    context = "\n".join([r.page_content for r in results])

    return context



def generate_xpath(dom_context, input_xpath):

    llm = ChatGroq(
        model="llama-3.3-70b-versatile",
        api_key=os.getenv("GROQ_API_KEY"),
    )

    prompt = f"""
    You are a Senior Automation Test Engineer with 20+ years of experience in Selenium automation.

    DOM Context:
    {dom_context}

    Target Element Description:
    {input_xpath}

    TASK:
    Identify the correct element from the DOM context and generate stable selectors.

    Selectors to Generate:
    1. Primary XPath
    2. XPath using text()
    3. XPath using contains()
    4. XPath using attribute combinations
    5. XPath using id
    6. XPath using class
    7. XPath using XPath Axes
    8. CSS Selector
    9. Accessibility locator if available

    GENERAL RULES
    - Avoid absolute XPath like /html/body/div.
    - Avoid index-based XPath like div[1], span[2].
    - Prefer relative XPath (//).
    - Prefer unique attributes.
    - Prefer readable and maintainable selectors.

    ATTRIBUTE PRIORITY
    1. id
    2. name
    3. aria-label
    4. data-* attributes
    5. placeholder
    6. title
    7. class
    8. text()

    XPATH AXES RULES
    Use XPath axes when direct attributes are not sufficient.

    Available Axes:
    - parent::
    - child::
    - ancestor::
    - descendant::
    - following::
    - preceding::
    - following-sibling::
    - preceding-sibling::
    - self::

    CSS SELECTOR RULES
    - Prefer id (#id)
    - Prefer class (.class)
    - Prefer attribute selectors
    - Avoid long parent chains.
    
    XPATH AXES RULES
    Use XPath axes when the target element does not have unique attributes.

    Rules:
    - Use axes to locate elements based on their relationship with nearby elements.
    - Prefer locating stable reference elements such as labels, headings, or parent containers.
    - Avoid index-based navigation unless absolutely necessary.
    - Combine axes with attributes or text() for better stability.

    Common XPath Axes Usage:

    1. parent::
    Select the parent node of the current element.
    Example:
    //input[@id='email']/parent::div

    2. child::
    Select direct children of the current node.
    Example:
    //div[@class='form-group']/child::input

    3. ancestor::
    Select any ancestor (parent, grandparent, etc.).
    Example:
    //span[text()='Login']/ancestor::button

    4. descendant::
    Select any nested child element.
    Example:
    //div[@id='container']/descendant::button

    5. following::
    Select nodes appearing after the current node in the DOM.
    Example:
    //label[text()='Password']/following::input

    6. preceding::
    Select nodes appearing before the current node.
    Example:
    //button[@type='submit']/preceding::label

    7. following-sibling::
    Select the next element at the same DOM level.
    Example:
    //label[text()='Username']/following-sibling::input

    8. preceding-sibling::
    Select the previous element at the same DOM level.
    Example:
    //input[@name='email']/preceding-sibling::label

    9. self::
    Select the current node itself.
    Example:
    //button[@id='login']/self::button
    
    
    STRICT OUTPUT RULES
    - Do NOT include explanations.
    - Do NOT include markdown.
    - Do NOT include headings.
    - Do NOT include code blocks.
    - Do NOT include reasoning.
    - Return ONLY the JSON output.
    - If a locator is not available, return "Not available".

    OUTPUT FORMAT (STRICT JSON ONLY)

[
{{
    "primary_xpath": "<best stable xpath>",
    "xpath_using_id": "<xpath using id if available>",
    "xpath_using_name": "<xpath using name attribute>",
    "xpath_using_text": "<xpath using text()>",
    "xpath_using_contains": "<xpath using contains()>",
    "xpath_using_class": "<xpath using class>",
    "xpath_using_attribute_combination": "<xpath combining multiple attributes>",
    "xpath_using_axes": "<xpath using axes>",
    "xpath_using_position": "<xpath using position if unavoidable>",
    "alternative_xpath_1": "<alternative xpath>",
    "alternative_xpath_2": "<alternative xpath>",
    "css_selector": "<css selector>",
    "accessibility_locator": "<locator using aria-label, role, or name>"
}}
]

    """

    response = llm.invoke(prompt)

    return response.content



def ai_xpath_generator(user_input_xpath):

    query = user_input_xpath

    dom_context = retrieve_dom_context(query)

    result = generate_xpath(dom_context, user_input_xpath)

    # print("\n--- Retrieved DOM Context ---\n")
    # print(dom_context)

    print("\n--- AI Generated XPath ---\n")
    import json

    # Convert string to Python object
    data = json.loads(result)

    # Write to file
    with open("generated_locators.json", "w", encoding="utf-8") as f:
        json.dump(data, f, indent=4)

    print("Locators saved to generated_locators.json")