using System;
using System.IO;
using System.Threading.Tasks;
using tree_matching_csharp;

namespace my_sftm_csharp
{
    class Program
    {
        public static SftmTreeMatcher.Parameters _parameters = new SftmTreeMatcher.Parameters
        {
            LimitNeighbors = 100,
            MetropolisParameters = new Metropolis.Parameters
            {
                Gamma        = 0.9f,
                Lambda       = 0.7f,
                NbIterations = 10,
            },
            NoMatchCost                    = 1.2,
            MaxPenalizationChildren        = 0.4,
            MaxPenalizationParentsChildren = 0.2,
            PropagationParameters = new SimilarityPropagation.Parameters()
            {
                Envelop = new[] {0.8, 0.1, 0.01},
                Parent     = 0.25,
                Sibling    = 0.0,
                SiblingInv = 0.0,
                ParentInv  = 0.7,
                Children   = 0.1
            },
            MaxTokenAppearance = n => (int) Math.Sqrt(n)
        };

        static async Task Main(string[] args)
        {
            if (args.Length < 2)
            {
                Console.WriteLine("Usage: my_sftm_csharp <source.xml> <target.xml>");
                return;
            }

            var sourcePath = args[0];
            var targetPath = args[1];

            if (!File.Exists(sourcePath) || !File.Exists(targetPath))
            {
                Console.WriteLine("Error: One or both input files do not exist.");
                return;
            }

            var source = await File.ReadAllTextAsync(sourcePath);
            var target = await File.ReadAllTextAsync(targetPath);

            var treeMatcher = new SftmTreeMatcher(_parameters);
            var websiteMatcher = new WebsiteMatcher(treeMatcher);

            var matching = await websiteMatcher.MatchWebsites(source, target);
            var resultJson = new
            {
                precision = matching.precision,
                recall = matching.recall,
                f1_score = matching.f1Score,
                true_positives = matching.truePositives,
                false_positives = matching.falsePositives,
                false_negatives = matching.falseNegatives
            };

            Console.WriteLine(System.Text.Json.JsonSerializer.Serialize(resultJson));

        }
    }
}
