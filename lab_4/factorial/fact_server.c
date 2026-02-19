#include "fact.h"

int * fact_1_svc(u_int *a, struct svc_req *rqstp)
{
    static int result = 1;

    result = 1;
    for (int i = 1; i <= *a; i++)
        result *= i;

    return &result;
}
