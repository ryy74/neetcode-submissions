"""
Definition of Interval:
class Interval(object):
    def __init__(self, start, end):
        self.start = start
        self.end = end
"""

class Solution:
    def minMeetingRooms(self, intervals: List[Interval]) -> int:
        events = []

        for x in intervals:
            events.append((x.start, 1))
            events.append((x.end, -1))
        
        events.sort(key=lambda x: (x[0], x[1]))

        rooms, max_rooms = 0, 0

        for time, change in events:
            rooms += change
            max_rooms = max(rooms, max_rooms)
        
        return max_rooms
