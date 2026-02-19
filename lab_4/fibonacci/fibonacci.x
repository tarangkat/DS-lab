struct fib_array{
    int arr<>;
};

program fib_prog{
    version fib_vers{
        fib_array fib(unsigned)=1;
    }=1;
}=0x4562881;