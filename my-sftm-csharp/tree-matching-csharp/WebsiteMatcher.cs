using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Linq;
using System.Threading.Tasks;

namespace tree_matching_csharp
{
    public class WebsiteMatcher : IWebsiteMatcher
    {
        public class Result
        {
            public int falsePositives { get; set; }
            public int falseNegatives { get; set; }
            public int truePositives { get; set; }
            public double precision { get; set; }
            public double recall { get; set; }
            public double f1Score { get; set; }
            public IEnumerable<Edge>?             Matching             { get; set; }
            public long                          ComputationTime      { get; set; }
            public int                           Total                { get; set; }
        }

        private readonly ITreeMatcher _matcher;

        public WebsiteMatcher(ITreeMatcher matcher)
        {
            _matcher = matcher;
        }

        void PrintNodes(IEnumerable<Node> nodes, string label)
        {
            foreach (var node in nodes)
            {
                Console.WriteLine($"Node Value: {string.Join(", ", node.Value ?? new List<string>())}");
                var parentValue = node.Parent?.Value != null ? string.Join(", ", node.Parent.Value) : "null";
                Console.WriteLine($"Parent Value: {parentValue}");

                var leftSiblingValue = node.LeftSibling?.Value != null ? string.Join(", ", node.LeftSibling.Value) : "null";
                Console.WriteLine($"Left Sibling Value: {leftSiblingValue}");

                var childrenValues = node.Children != null && node.Children.Any()
                    ? string.Join(" | ", node.Children.Select(c => string.Join(", ", c.Value)))
                    : "none";
                Console.WriteLine($"Children Values: {childrenValues}");

                Console.WriteLine(new string('-', 70));
            }
        }

        public async Task<Result?> MatchWebsites(string source, string target)
        {
//            var sourceNodes = await DOM.WebpageToTree(source);
//            var targetNodes = await DOM.WebpageToTree(target);
            var sourceNodesXML = DOM.LoadXmlFromString(source);
            var sourceNodes = DOM.XmlToTree(sourceNodesXML);
            var targetNodesXML = DOM.LoadXmlFromString(target);
            var targetNodes = DOM.XmlToTree(targetNodesXML);

//            Console.WriteLine("=== Source Nodes ===");
//            PrintNodes(sourceNodes, "Source");
//            Console.WriteLine("=== Target Nodes ===");
//            PrintNodes(targetNodes, "Target");

            var minCount = Math.Min(sourceNodes.Count(), targetNodes.Count());

            var matching = await _matcher.MatchTrees(sourceNodes, targetNodes);
            if (matching == null)
                return null;
            
            var computationTime = matching.ComputationTime;

            var edges = matching.Edges.Distinct();

//            foreach (var edge in edges)
//            {
//                Console.WriteLine("=================================");
//
//                string sourceValue = edge.Source != null ? string.Join(", ", edge.Source.Value) : "null";
//                string targetValue = edge.Target != null ? string.Join(", ", edge.Target.Value) : "null";
//
//                Console.WriteLine($"Source → Target");
//                Console.WriteLine($"  {sourceValue} → {targetValue} ");
//                Console.WriteLine($"  Score: {edge.Score}");
//            }
//
//
//            Console.WriteLine("\n=== True Positives ===");
//            foreach (var edge in edges.Where(edge => edge.Source != null && edge.Target != null &&
//                                                                                                 edge.Source.Value.ToHashSet().SetEquals(edge.Target.Value.ToHashSet())))
//            {
//                Console.WriteLine($"Source: {string.Join(", ", edge.Source.Value)} → Target: {string.Join(", ", edge.Target.Value)}");
//            }
//
//            Console.WriteLine("\n=== False Positives ===");
//            foreach (var edge in edges.Where(edge => edge.Source != null && edge.Target == null))
//            {
//                Console.WriteLine($"Source: {string.Join(", ", edge.Source.Value)} → Target: null");
//            }
//
//            Console.WriteLine("\n=== False Negatives ===");
//            foreach (var edge in edges.Where(edge => edge.Source == null && edge.Target != null))
//            {
//                Console.WriteLine($"Source: null → Target: {string.Join(", ", edge.Target.Value)}");
//            }

            var falsePositives = edges.Count(edge => edge.Source != null && edge.Target == null);

            var falseNegatives = edges.Count(edge => edge.Source == null && edge.Target != null);

            var truePositives = edges.Count(edge => edge.Source != null && edge.Target != null &&
                                                    edge.Source.Value.ToHashSet().SetEquals(edge.Target.Value.ToHashSet()));

            var precision = (truePositives + falsePositives == 0)
                ? 0.0
                : (double) truePositives / (truePositives + falsePositives);

            var recall = (truePositives + falseNegatives == 0)
                ? 0.0
                : (double) truePositives / (truePositives + falseNegatives);

            var f1Score = (precision + recall == 0.0)
                ? 0.0
                : 2 * (precision * recall) / (precision + recall);

            return new Result
            {
                falsePositives = falsePositives,
                falseNegatives = falseNegatives,
                truePositives = truePositives,
                precision = precision,
                recall = recall,
                f1Score = f1Score,
                ComputationTime = computationTime,
                Total = minCount,
                Matching = matching.Edges
            };
        }

        private static bool IsSignaturePresent(IEnumerable<Node> nodes)
        {
            var nullSignatures = nodes.Where(n => n.Signature == null);

            return nullSignatures.Count() <= 0.2 * nodes.Count();
        }
    }
}