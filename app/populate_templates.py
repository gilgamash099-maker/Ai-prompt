#!/usr/bin/env python3
"""
Populates each of the 10 template files in app/src/main/java/com/example/data/templates/
with 40 rich, production-grade templates each, ensuring exactly 50 per category (500 total).
"""

import os
import re

TEMPLATES_DIR = "app/src/main/java/com/example/data/templates"

def build_template_code(t, cat_enum):
    tid, title, desc, persona, style_str, tags, steps, vars_list, body = t
    
    tags_code = ", ".join(f'"{x}"' for x in tags)
    steps_code = ",\n                ".join(f'"{x}"' for x in steps)
    vars_code = ",\n                ".join(
        f'TemplateVariable("{v[0]}", "{v[1]}", "{v[2]}", "{v[3]}")'
        for v in vars_list
    )
    
    # We escape $ for Kotlin multi-line strings
    escaped_body = body.strip().replace("$", "\\$")

    return f"""        PromptTemplate(
            id = "{tid}",
            title = "{title}",
            category = {cat_enum},
            shortDescription = "{desc}",
            rolePersona = "{persona}",
            recommendedStyle = {style_str},
            tags = listOf({tags_code}),
            structureSteps = listOf(
                {steps_code}
            ),
            variables = listOf(
                {vars_code}
            ),
            templateBody = \"\"\"
{escaped_body}
            \"\"\".trimIndent()
        )"""

def append_templates(filename, cat_enum, templates_list):
    path = os.path.join(TEMPLATES_DIR, filename)
    with open(path, "r", encoding="utf-8") as f:
        content = f.read()

    existing_ids = set(re.findall(r'id\s*=\s*"([^"]+)"', content))
    print(f"[{filename}] Existing count: {len(existing_ids)}")
    
    needed = 50 - len(existing_ids)
    if needed <= 0:
        print(f"[{filename}] Already has {len(existing_ids)} templates.")
        return

    to_add = [t for t in templates_list if t[0] not in existing_ids][:needed]
    print(f"[{filename}] Appending {len(to_add)} templates...")

    blocks = [build_template_code(t, cat_enum) for t in to_add]
    code_to_insert = ",\n\n" + ",\n\n".join(blocks)

    # Find the last closing parenthesis of the list
    # The file ends with:
    #     )
    # }
    match = re.search(r'(\n\s*\)\s*\n\})', content)
    if not match:
        match = re.search(r'(\n\s*\)\s*)', content)

    if match:
        idx = match.start(1)
        new_content = content[:idx] + code_to_insert + content[idx:]
        with open(path, "w", encoding="utf-8") as f:
            f.write(new_content)
        print(f"[{filename}] Saved! New count: {len(existing_ids) + len(to_add)}")
    else:
        print(f"[{filename}] ERROR: Could not find list closing parenthesis.")

print("Script framework ready.")
