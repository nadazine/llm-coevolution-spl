using System.Threading.Tasks;

namespace tree_matching_csharp
{
    public interface IWebsiteMatcher
    {
        Task<WebsiteMatcher.Result?> MatchWebsites(string source, string target);
    }
}