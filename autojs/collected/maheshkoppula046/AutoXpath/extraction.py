# def extract_source_code_of_webpage(driver, file_name="dom_shadow_dom.html"):

#     html = driver.execute_script("""
#     const skipTags = ["SCRIPT","STYLE","META","LINK","NOSCRIPT"];

#     function cleanAttributes(el){
#         let keep = ["id","class","name","type","role"];

#         for(let attr of [...el.attributes]){
#             if(!keep.includes(attr.name) && 
#                !attr.name.startsWith("data-") && 
#                !attr.name.startsWith("aria-")){
#                 el.removeAttribute(attr.name);
#             }
#         }
#     }

#     function getDOM(element, depth=0){

#         if(skipTags.includes(element.tagName)){
#             return "";
#         }

#         let clone = element.cloneNode(false);
#         cleanAttributes(clone);

#         let indent = "  ".repeat(depth);

#         let tag = clone.tagName.toLowerCase();
#         let attrs = "";

#         for(let attr of clone.attributes){
#             attrs += " " + attr.name + '="' + attr.value + '"';
#         }

#         let html = indent + "<" + tag + attrs + ">";

#         // add inner text if element has text and no children
#         if(element.children.length === 0 && element.innerText){
#             html += element.innerText.trim();
#         }

#         html += "</" + tag + ">\\n";

#         // handle shadow DOM
#         if(element.shadowRoot){
#             html += indent + "<shadow-root>\\n";
#             html += element.shadowRoot.innerHTML + "\\n";
#             html += indent + "</shadow-root>\\n";
#         }

#         for(let child of element.children){
#             html += getDOM(child, depth + 1);
#         }

#         return html;
#     }

#     return getDOM(document.body);
#     """)

#     with open(file_name, "w", encoding="utf-8") as f:
#         f.write(html)

#     print("Clean DOM with text saved:", file_name)

from rag_model import build_dom_index
def extract_source_code_of_webpage(driver, file_name="dom_shadow_dom.html"):

    html = driver.execute_script("""
    const skipTags = ["SCRIPT","STYLE","META","LINK","NOSCRIPT"];

    function cleanAttributes(el){
        let keep = ["id","class","name","type","role"];

        for(let attr of [...el.attributes]){
            if(!keep.includes(attr.name) &&
               !attr.name.startsWith("data-") &&
               !attr.name.startsWith("aria-")){
                el.removeAttribute(attr.name);
            }
        }
    }

    function walk(node, depth=0){

        if(node.tagName && skipTags.includes(node.tagName)){
            return "";
        }

        let indent = "  ".repeat(depth);
        let tag = node.tagName ? node.tagName.toLowerCase() : "";

        let attrs = "";
        if(node.attributes){
            for(let attr of node.attributes){
                attrs += " " + attr.name + '="' + attr.value + '"';
            }
        }

        let html = "";

        if(tag){
            html += indent + "<" + tag + attrs + ">\\n";
        }

        // text
        if(node.children.length === 0 && node.innerText){
            html += indent + "  " + node.innerText.trim() + "\\n";
        }

        // normal DOM
        for(let child of node.children){
            html += walk(child, depth + 1);
        }

        // shadow DOM
        if(node.shadowRoot){
            html += indent + "  <shadow-root>\\n";

            for(let child of node.shadowRoot.children){
                html += walk(child, depth + 2);
            }

            html += indent + "  </shadow-root>\\n";
        }

        if(tag){
            html += indent + "</" + tag + ">\\n";
        }

        return html;
    }

    return walk(document.body);
    """)

    with open(file_name, "w", encoding="utf-8") as f:
        f.write(html)

    print("DOM + Shadow DOM saved:", file_name)
    build_dom_index(file_name)
    