#include "fact.h"

int main(int argc, char *argv[])
{
    CLIENT *clnt;
    u_int num;
    int *result;

    if (argc != 3) {
        printf("Usage: %s <host> <number>\n", argv[0]);
        return 1;
    }

    num = atoi(argv[2]);
    clnt = clnt_create(argv[1], FACT_PROG, FACT_VER, "tcp");

    result = fact_1(&num, clnt);
    printf("Factorial(%d) = %d\n", num, *result);

    clnt_destroy(clnt);
    return 0;
}
