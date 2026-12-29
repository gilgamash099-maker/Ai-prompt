#!/usr/bin/env python3
import os
import re

TEMPLATES_DIR = "app/src/main/java/com/example/data/templates"

def make_template_code(item, cat_enum, default_style):
    tid, title, desc, persona, style_str, tags, steps, vars_list, body = item
    
    tags_code = ", ".join(f'"{t}"' for t in tags)
    steps_code = ",\n                ".join(f'"{s}"' for s in steps)
    
    vars_code = ",\n                ".join(
        f'TemplateVariable("{v[0]}", "{v[1]}", "{v[2]}", "{v[3]}")'
        for v in vars_list
    )
    
    body_clean = body.strip().replace('"', '\\"').replace('$', '\\$')
    
    # We construct a multiline Kotlin string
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
{body.strip()}
            \"\"\".trimIndent()
        )"""

def process_file(filename, cat_enum, default_style, templates_list):
    path = os.path.join(TEMPLATES_DIR, filename)
    with open(path, "r", encoding="utf-8") as f:
        content = f.read()

    # Find existing IDs
    existing_ids = set(re.findall(r'id\s*=\s*"([^"]+)"', content))
    print(f"{filename}: currently {len(existing_ids)} templates")
    
    needed = 50 - len(existing_ids)
    if needed <= 0:
        print(f"{filename} already has {len(existing_ids)} templates.")
        return

    # Filter out templates that already exist
    new_templates = [t for t in templates_list if t[0] not in existing_ids][:needed]
    print(f"Adding {len(new_templates)} new templates to {filename}")

    # Format new templates
    code_blocks = [make_template_code(t, cat_enum, default_style) for t in new_templates]
    combined_code = ",\n\n" + ",\n\n".join(code_blocks)

    # Insert before the last closing of listOf(...)
    # Look for the last `    )` or `    )\n}` at the end of the file
    pattern = r'(\n\s*\)\s*\n\})'
    match = list(re.finditer(pattern, content))
    if not match:
        # try finding just `\n    )\n`
        pattern = r'(\n\s*\)\s*)'
        match = list(re.finditer(pattern, content))

    if match:
        last_match = match[-1]
        start_idx = last_match.start(1)
        new_content = content[:start_idx] + combined_code + content[start_idx:]
        with open(path, "w", encoding="utf-8") as f:
            f.write(new_content)
        print(f"Successfully updated {filename}")
    else:
        print(f"ERROR: Could not find insertion point in {filename}")

# Run verify
print("Helper ready")
