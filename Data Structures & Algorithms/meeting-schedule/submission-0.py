"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def canAttendMeetings(self, intervals: List[Interval]) -> bool:
        intervals.sort(key=lambda meeting: meeting.start)

        prev_end = -1

        for meeting in intervals:
            if prev_end > meeting.start:
                return False
            
            prev_end = meeting.end
        
        return True