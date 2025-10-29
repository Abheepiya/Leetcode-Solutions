
char* toLowerCase(char* s) {
    for(int i=0;s[i]!='\0';i++){
        // uppercase
        if(s[i]>='A' && s[i]<='Z'){
            s[i] += 32;
        }
    }
    return s;
}
