package data.format;

// This record is for get the return code + message of the Cpp code
public record CppReturn(int exitCode, String returnMessage) {}
