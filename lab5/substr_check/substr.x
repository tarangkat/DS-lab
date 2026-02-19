struct str{
    char str1<>;
    char str2<>;
};

program Sub_Prog{
    version Sub_Vers{
        int sub(str)=1;
    }=1;
}=0x4562866;