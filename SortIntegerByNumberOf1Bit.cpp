#include <vector>
#include <algorithm>

using namespace std;

class SortIntegerByNumberOfOneBit {
public:
    vector<int> sortByBits(vector<int>& arr) {
        const int MAXV = 10000;
        
        vector<int> freq(MAXV + 1, 0);
        for (int x : arr)
            freq[x]++;
        vector<vector<int>> buckets(15);
        for (int v = 0; v <= MAXV; v++) {
            if (freq[v] > 0) {
                int bits = __builtin_popcount(v);
                while (freq[v]--)
                    buckets[bits].push_back(v);
            }
        }
        
        vector<int> result;
        for (int i = 0; i < 15; i++)
            for (int x : buckets[i])
                result.push_back(x);
        
        return result;
    }
};