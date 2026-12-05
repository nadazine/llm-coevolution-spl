import os
import sys
import xml.etree.ElementTree as ET

def generate_xml(directory, output_file):
    def add_elements(parent, path):
        for item in sorted(os.listdir(path)):
            full_path = os.path.join(path, item)
            if os.path.isdir(full_path):
                folder_element = ET.SubElement(parent, "folder", name=item)
                add_elements(folder_element, full_path)
            else:
                ET.SubElement(parent, "file", name=item)

    root = ET.Element("directory", name=os.path.basename(directory))
    add_elements(root, directory)

    tree = ET.ElementTree(root)
    ET.indent(tree, space="\t", level=0)
    tree.write(output_file, encoding="utf-8", xml_declaration=True)
    print(f"XML structure generated : {output_file}")

if __name__ == "__main__":
    if len(sys.argv) != 3:
        print("Usage: python3 generate_structure.py <folder> <output.xml>")
        sys.exit(1)

    input_dir = sys.argv[1]
    output_xml = sys.argv[2]

    generate_xml(input_dir, output_xml)

    if not os.path.isdir(input_dir):
        print(f"Error : {input_dir} does not exist.")
        sys.exit(1)