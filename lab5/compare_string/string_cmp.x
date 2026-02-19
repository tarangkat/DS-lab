struct str{
    char str1<>;
    char str2<>;
};

program Cmp_Prog{
    version Cmp_Vers{
        int cmp(str)=1;
    }=1;
}=0x4562865;