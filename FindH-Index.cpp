#include <iostream>
#include <vector>
using namespace std;

class FindHIndex {
public:
    int hIndex(vector<int>& citations) {
        int n = citations.size();
        vector<int> count(n + 1, 0);
        
        for (int c : citations) {
            if (c >= n) {
                count[n]++;
            } else {
                count[c]++;
            }
        }
        
        int h = 0;
        for (int i = n; i >= 0; i--) {
            h += count[i];
            if (h >= i) {
                return i;
            }
        }
        
        return 0;
    }
};

int main(){
    FindHIndex  fi;
    vector<int> citations = {3, 0, 6, 1, 5};
    cout << "H-Index: " << fi.hIndex(citations) << endl;
    return 0;
}