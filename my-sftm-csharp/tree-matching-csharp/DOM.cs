using System;
using System.Collections;
using System.Collections.Generic;
using System.Linq;
using System.Reflection;
using System.Text.RegularExpressions;
using System.Threading.Tasks;
using System.Xml;
using System.Xml.Linq;
using AngleSharp;
using AngleSharp.Dom;
using HtmlAgilityPack;
using MoreLinq.Extensions;
using Nest;

namespace tree_matching_csharp
{
public static class DOM
{
    public const string AttributeName = "signature";
    public const int MaxTokenPerValue = 8;

    private static IEnumerable<string> TokenizeValue(string value)
    {
        var valueTokens = Regex.Replace(value, @"\W+", " ").Split(" ")
            .Where(s => !string.IsNullOrWhiteSpace(s))
            .ToList();

        if (!valueTokens.Any())
            return new List<string>();

        var hash = value;
        if (valueTokens.Count > 1)
            valueTokens.Add(hash);

        return valueTokens.Count < MaxTokenPerValue ? valueTokens : new List<string> { hash };
    }

    private static IEnumerable<string> TokenizeAttributes(XmlAttribute attr)
    {
        if (attr.Name == AttributeName || attr.Name.StartsWith("data"))
            return new string[] { };

        var tokens = new List<string> { attr.Name };
        if (string.IsNullOrWhiteSpace(attr.Value)) return tokens;

        tokens.AddRange(TokenizeValue(attr.Value).Select(v => $"{attr.Name}:{v}"));

        return tokens;
    }

    private static string GetOwnContent(XmlNode node)
    {
        var textNodes = node.ChildNodes
            .OfType<XmlText>()
            .Select(n => n.Value
                .Replace("\n", "")
                .Replace("\t", "")
                .Replace("\r", "")
                .ToLower()
                .Trim())
            .Where(n => !string.IsNullOrWhiteSpace(n));

        return string.Join(" ", textNodes);
    }

    private static List<string> TokenizeNode(XmlElement el)
    {
        var tokens = new List<string> { el.Name };

        foreach (XmlAttribute attr in el.Attributes)
        {
            tokens.AddRange(TokenizeAttributes(attr).Select(v => $"{el.Name}:{v}"));
        }

        var content = GetOwnContent(el);
        var contentTokens = TokenizeValue(content).Select(v => $"{el.Name}:content:{v}");
        tokens.AddRange(contentTokens);

        return tokens;
    }

    private static string GetNewXPath(XmlNode el, string partialXPath)
    {
        if (el.ParentNode == null)
            return "/" + el.Name;

        var siblingsWithSameName = el.ParentNode.ChildNodes
            .OfType<XmlElement>()
            .Where(e => e.Name == el.Name)
            .ToList();

        int index = siblingsWithSameName.IndexOf((XmlElement)el);
        string brackets = siblingsWithSameName.Count > 1 ? $"[{index}]" : "";

        return partialXPath + "/" + el.Name + brackets;
    }

    public static IEnumerable<Node> XmlToTree(XmlDocument doc)
    {
        var nodes = new List<Node>();

        Node Copy(XmlElement el, Node parentNode, Node leftSibling, string partialXPath)
        {
            var newXPath = GetNewXPath(el, partialXPath);
            var tokenizedNode = TokenizeNode(el);
            tokenizedNode.Add(newXPath);

            var signatureAttr = el.GetAttributeNode(AttributeName);
            var node = new Node
            {
                Value = tokenizedNode,
                Signature = signatureAttr?.Value,
                Parent = parentNode,
                LeftSibling = leftSibling
            };

            nodes.Add(node);

            Node prevChild = null;
            foreach (XmlNode child in el.ChildNodes)
            {
                if (child is XmlElement childElement)
                    prevChild = Copy(childElement, node, prevChild, newXPath);
            }

            return node;
        }

        var root = doc.DocumentElement;
        Copy(root, null, null, "");

        return nodes;
    }

    public static XmlDocument LoadXmlFromString(string xml)
    {
        var doc = new XmlDocument();
        doc.LoadXml(xml);
        return doc;
    }
}
}