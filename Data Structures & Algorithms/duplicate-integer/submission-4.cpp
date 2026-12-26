class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        unordered_set<int> hashTable(0);
        for (auto ele: nums) {
            if ( hashTable.find(ele) != hashTable.end() )
                return true;
            hashTable.insert(ele);
        }
        return false;
    }
};