#include <stdbool.h>
#include <string.h>

bool areIsomorphic(char* s1, char* s2) {
    int n = strlen(s1);
    int m = strlen(s2);

    if (n != m) return false;

    int map1[256] = {0};
    int map2[256] = {0};

    for (int i = 0; i < n; i++) {
        if (map1[(unsigned char)s1[i]] != map2[(unsigned char)s2[i]]) {
            return false;
        }
        map1[(unsigned char)s1[i]] = i + 1;
        map2[(unsigned char)s2[i]] = i + 1;
    }

    return true;
}
int main() {
    char s1[100], s2[100];
    scanf("%s %s", s1, s2);
    if (areIsomorphic(s1, s2)) {
        printf("True\n");
    } else {
        printf("False\n");
    }
    return 0;
}