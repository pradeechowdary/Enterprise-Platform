#include <iostream>
#include <fstream>
#include <string>
#include <unordered_map>
#include <sstream>

/**
 * Simple configuration parser for key=value files.  Lines starting with '#'
 * are treated as comments.  Blank lines are ignored.  Invalid lines will
 * cause a warning to be printed to stderr but will not abort execution.
 */
int main(int argc, char* argv[]) {
    if (argc != 2) {
        std::cerr << "Usage: " << argv[0] << " <config-file>" << std::endl;
        return 1;
    }
    std::string filePath = argv[1];
    std::ifstream file(filePath);
    if (!file.is_open()) {
        std::cerr << "Failed to open file: " << filePath << std::endl;
        return 1;
    }
    std::unordered_map<std::string, std::string> config;
    std::string line;
    int lineNumber = 0;
    while (std::getline(file, line)) {
        ++lineNumber;
        // trim leading and trailing whitespace
        auto start = line.find_first_not_of(" \t");
        if (start == std::string::npos) continue;
        if (line[start] == '#') continue; // comment
        auto delim = line.find('=');
        if (delim == std::string::npos) {
            std::cerr << "Warning: invalid line " << lineNumber << ": " << line << std::endl;
            continue;
        }
        std::string key = line.substr(0, delim);
        std::string value = line.substr(delim + 1);
        // trim whitespace from key and value
        key.erase(key.find_last_not_of(" \t") + 1);
        key.erase(0, key.find_first_not_of(" \t"));
        value.erase(value.find_last_not_of(" \t") + 1);
        value.erase(0, value.find_first_not_of(" \t"));
        config[key] = value;
    }
    file.close();
    for (const auto& [key, value] : config) {
        std::cout << key << "=" << value << std::endl;
    }
    return 0;
}